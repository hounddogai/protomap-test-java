package com.acme.finance.leasing.remeasurement.baseline;

/** How screens and exports show a tiered remeasurement adjustment. */
public record TieredRemeasurementAdjustmentView(
        String code,
        String name,
        String valueDate,
        String bookingDate,
        String source,
        String phone,
        String approvalLimit,
        String statusLabel) {}
