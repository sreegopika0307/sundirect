
package com.sundirect.sundirect.repo;
import com.sundirect.sundirect.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer, Long> {}
