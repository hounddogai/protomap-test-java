package com.acme.finance.closeops.reconciliation.rollup;

/** How screens and exports show a batched reconciliation forecast. */
public record BatchedReconciliationForecastView(
        String codeText,
        String label,
        String notes,
        String titleText,
        String cost,
        String durationMinutes,
        String unitText,
        String updatedAtText,
        String graceDaysText,
        String startsAtText,
        String statusLabel) {}
