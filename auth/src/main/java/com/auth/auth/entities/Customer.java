package com.auth.auth.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "customers",
        indexes = {
                @Index(name = "idx_customer_phone", columnList = "phone"),
                @Index(name = "idx_customer_gstin", columnList = "gstin")
        }
)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Person name (who you talk to)
    @Column(nullable = false)
    private String name;

    // Business / shop name (optional)
    private String shopName;

    @Column(nullable = false, length = 15)
    private String phone;

    @Column(length = 500)
    private String address;

    // GST number (NULL for individuals)
    @Column(unique = true, length = 15)
    private String gstin;

    // Audit fields
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
