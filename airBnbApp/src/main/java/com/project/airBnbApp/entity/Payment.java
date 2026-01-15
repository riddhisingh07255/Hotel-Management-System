package com.project.airBnbApp.entity;

import com.project.airBnbApp.entity.enums.PaymentService;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity


public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true,nullable = false)
    private String transactionId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)

    private PaymentService paymentService;

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal Amount;
}
