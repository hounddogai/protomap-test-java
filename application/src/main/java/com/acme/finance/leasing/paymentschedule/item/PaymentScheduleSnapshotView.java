package com.acme.finance.leasing.paymentschedule.item;

/** How screens and exports show a payment schedule snapshot. */
public record PaymentScheduleSnapshotView(
        String code,
        String labelText,
        String limit,
        String exposure,
        String unit,
        String approved,
        String rate,
        String contactEmail,
        String statusLabel) {}
