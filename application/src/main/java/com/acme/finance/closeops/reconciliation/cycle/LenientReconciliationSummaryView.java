package com.acme.finance.closeops.reconciliation.cycle;

/** How screens and exports show a lenient reconciliation summary. */
public record LenientReconciliationSummaryView(
        String code,
        String label,
        String exposure,
        String retriesText,
        String expiresAt,
        String active,
        String graceDays,
        String principal,
        String statusLabel) {}
