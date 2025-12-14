package com.auth.auth.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String invoiceNumber;

    private LocalDate invoiceDate;
    private LocalDate dueDate;

    // 🔹 SELLER (YOU)
    @ManyToOne(optional = false)
    @JoinColumn(name = "seller_id")
    private BusinessEntity seller;

    // 🔹 BUYER (HIM)
    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // 🔹 LINE ITEMS
    @OneToMany(
            mappedBy = "invoice",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<InvoiceItem> items = new ArrayList<>();

    // 🔹 AMOUNTS
    private Double subTotal;

    private Boolean taxApplicable;

    private Double cgstRate;
    private Double sgstRate;
    private Double igstRate;

    private Double totalTax;
    private Double totalAmount;

    private Double paidAmount = 0.0;

    // 🔹 STATUS
    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

    // 🔹 AUDIT
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
