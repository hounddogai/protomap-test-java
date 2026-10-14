package com.acme.finance.closeops.reconciliation.bundle;

/** How screens and exports show a reconciliation bundle. */
public record ReconciliationBundleView(
        String codeText,
        String nameText,
        String taxRate,
        String windowDaysText,
        String fxRateText,
        String statusLabel) {}
