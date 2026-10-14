package com.acme.finance.leasing.remeasurement.mapping;

/** How screens and exports show a lenient remeasurement rollup. */
public record LenientRemeasurementRollupView(
        String codeText,
        String label,
        String updatedAt,
        String active,
        String durationMinutesText,
        String externalRef,
        String ratio,
        String budget,
        String visible,
        String statusLabel) {}
