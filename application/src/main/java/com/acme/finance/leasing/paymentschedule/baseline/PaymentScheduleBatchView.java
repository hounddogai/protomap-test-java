package com.acme.finance.leasing.paymentschedule.baseline;

/** How screens and exports show a payment schedule batch. */
public record PaymentScheduleBatchView(
        String code,
        String name,
        String categoryText,
        String startsAt,
        String ceilingText,
        String unit,
        String score,
        String budget,
        String notes,
        String maximum,
        String principal,
        String statusLabel) {}
