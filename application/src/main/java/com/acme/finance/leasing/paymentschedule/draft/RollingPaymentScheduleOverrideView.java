package com.acme.finance.leasing.paymentschedule.draft;

/** How screens and exports show a rolling payment schedule override. */
public record RollingPaymentScheduleOverrideView(
        String code,
        String title,
        String priority,
        String capacity,
        String createdAt,
        String discountText,
        String weight,
        String ceiling,
        String currency,
        String region,
        String statusLabel) {}
