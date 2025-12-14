package com.auth.auth.entities;

import jakarta.persistence.*;

@Entity
@Table(name ="invoice_items")
public class InvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private Integer quantity;
    private Double price;

    @ManyToOne(optional = false)
    private Invoice invoice;
}
