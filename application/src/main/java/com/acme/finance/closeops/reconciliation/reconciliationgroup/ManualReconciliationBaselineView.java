package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** How screens and exports show a manual reconciliation baseline. */
public record ManualReconciliationBaselineView(
        String code,
        String title,
        String categoryText,
        String checksum,
        String margin,
        String statusLabel) {}
