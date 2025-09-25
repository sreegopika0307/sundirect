package com.sundirect.sundirect.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Box box;

    @ManyToOne
    private PackageEntity packageEntity;

    @ManyToOne
    private Customer customer;

    private String status; // Pending, Completed
}
