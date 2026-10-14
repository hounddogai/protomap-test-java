package com.acme.finance.closeops.reconciliation.cycle;

/** How screens and exports show a global reconciliation summary. */
public record GlobalReconciliationSummaryView(
        String code,
        String title,
        String costCenter,
        String exposureText,
        String unit,
        String segmentText,
        String ceiling,
        String statusLabel) {}
