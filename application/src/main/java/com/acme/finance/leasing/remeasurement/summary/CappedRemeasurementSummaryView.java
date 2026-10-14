package com.acme.finance.leasing.remeasurement.summary;

/** How screens and exports show a capped remeasurement summary. */
public record CappedRemeasurementSummaryView(
        String codeText,
        String label,
        String localeText,
        String phone,
        String ownerId,
        String notes,
        String unit,
        String taxRate,
        String statusLabel) {}
