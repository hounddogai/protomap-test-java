package com.acme.finance.leasing.remeasurement.mapping;

/** How screens and exports show a pending remeasurement snapshot. */
public record PendingRemeasurementSnapshotView(
        String code,
        String labelText,
        String rate,
        String reviewerText,
        String summary,
        String exposure,
        String notes,
        String interestRateText,
        String statusLabel) {}
