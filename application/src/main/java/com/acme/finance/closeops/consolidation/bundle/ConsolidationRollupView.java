package com.acme.finance.closeops.consolidation.bundle;

/** How screens and exports show a consolidation rollup. */
public record ConsolidationRollupView(
        String code,
        String label,
        String locale,
        String title,
        String summary,
        String bookingDate,
        String approved,
        String threshold,
        String ceiling,
        String fxRateText,
        String priorityText,
        String statusLabel) {}
