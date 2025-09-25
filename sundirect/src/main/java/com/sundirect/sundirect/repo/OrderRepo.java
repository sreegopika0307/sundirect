
package com.sundirect.sundirect.repo;
import com.sundirect.sundirect.entity.OrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<OrderDetails, Long> {}
