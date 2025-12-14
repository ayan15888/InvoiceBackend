package com.auth.auth.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "businesses",
        indexes = {
                @Index(name = "idx_business_phone", columnList = "phone"),
                @Index(name = "idx_business_gstin", columnList = "gstin")
        }
)
public class BusinessEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Shop / company name shown on invoice
    @Column(nullable = false)
    private String shopName;

    // Owner or contact person
    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false, length = 15)
    private String phone;

    @Column(nullable = false, length = 500)
    private String address;

    // GSTIN is mandatory for a business issuing invoices
    @Column(nullable = false, unique = true, length = 15)
    private String gstin;

    // Audit fields
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
