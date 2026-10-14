package com.acme.finance.leasing.remeasurement.claim;

/** How screens and exports show a fallback remeasurement rollup. */
public record FallbackRemeasurementRollupView(
        String codeText,
        String nameText,
        String counterparty,
        String exposure,
        String valueDate,
        String taxRate,
        String retries,
        String fxRate,
        String statusLabel) {}
