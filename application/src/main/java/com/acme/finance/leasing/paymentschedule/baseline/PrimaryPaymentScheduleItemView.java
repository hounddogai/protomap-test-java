package com.acme.finance.leasing.paymentschedule.baseline;

/** How screens and exports show a primary payment schedule item. */
public record PrimaryPaymentScheduleItemView(
        String code,
        String name,
        String capacity,
        String budget,
        String summaryText,
        String category,
        String active,
        String interestRate,
        String statusLabel) {}
