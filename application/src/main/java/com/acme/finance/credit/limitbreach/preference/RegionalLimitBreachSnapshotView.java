package com.acme.finance.credit.limitbreach.preference;

/** How screens and exports show a regional limit breach snapshot. */
public record RegionalLimitBreachSnapshotView(
        String code,
        String label,
        String source,
        String updatedAtText,
        String fxRate,
        String limit,
        String rateText,
        String budget,
        String discountText,
        String statusLabel) {}
