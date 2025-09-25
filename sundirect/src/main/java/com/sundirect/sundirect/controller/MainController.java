
package com.sundirect.sundirect.controller;

import com.sundirect.sundirect.entity.*;
import com.sundirect.sundirect.repo.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired private BoxRepo boxRepo;
    @Autowired private PackageRepo packageRepo;
    @Autowired private CustomerRepo customerRepo;
    @Autowired private OrderRepo orderRepo;

    // Subscription Plans
    @GetMapping("/plans")
    public List<PackageEntity> getPlans() {
        return packageRepo.findAll();
    }

    // Step 1 - Boxes
    @GetMapping("/boxes")
    public List<Box> getBoxes() {
        return boxRepo.findAll();
    }

    // Step 2 - Packages
    @GetMapping("/packages")
    public List<PackageEntity> getPackages() {
        return packageRepo.findAll();
    }

    // Step 3 - Register Customer + Order
    @PostMapping("/register")
    public OrderDetails registerCustomer(@RequestParam String name,
                                         @RequestParam String phone,
                                         @RequestParam String address,
                                         @RequestParam Long boxId,
                                         @RequestParam Long packageId) {

        Customer customer = new Customer(null, name, phone, address);
        customerRepo.save(customer);

        Box box = boxRepo.findById(boxId).orElseThrow();
        PackageEntity pkg = packageRepo.findById(packageId).orElseThrow();

        OrderDetails order = new OrderDetails(null, box, pkg, customer, "Pending");
        return orderRepo.save(order);
    }

    // Step 4 - Payment
    @PostMapping("/payment/{orderId}")
    public OrderDetails makePayment(@PathVariable Long orderId) {
        OrderDetails order = orderRepo.findById(orderId).orElseThrow();
        order.setStatus("Completed");
        return orderRepo.save(order);
    }
}
