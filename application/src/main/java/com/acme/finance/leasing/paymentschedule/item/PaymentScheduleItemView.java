package com.acme.finance.leasing.paymentschedule.item;

/** How screens and exports show a payment schedule item. */
public record PaymentScheduleItemView(
        String code,
        String name,
        String costCenterText,
        String versionText,
        String category,
        String scoreText,
        String margin,
        String endsAt,
        String taxRate,
        String createdAt,
        String statusLabel) {}
