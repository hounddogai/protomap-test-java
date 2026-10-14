package com.acme.finance.leasing.paymentschedule.window;

/** How screens and exports show a payment schedule milestone. */
public record PaymentScheduleMilestoneView(
        String code,
        String label,
        String minimum,
        String summary,
        String interestRate,
        String invoiceRef,
        String createdAt,
        String updatedAt,
        String graceDaysText,
        String quantity,
        String statusLabel) {}
