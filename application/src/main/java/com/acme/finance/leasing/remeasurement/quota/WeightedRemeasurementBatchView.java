package com.acme.finance.leasing.remeasurement.quota;

/** How screens and exports show a weighted remeasurement batch. */
public record WeightedRemeasurementBatchView(
        String code,
        String titleText,
        String capacityText,
        String reviewer,
        String visible,
        String approvedText,
        String endsAt,
        String updatedAtText,
        String statusLabel) {}
