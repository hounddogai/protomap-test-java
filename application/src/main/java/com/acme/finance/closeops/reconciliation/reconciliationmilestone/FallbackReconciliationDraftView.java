package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** How screens and exports show a fallback reconciliation draft. */
public record FallbackReconciliationDraftView(
        String code,
        String label,
        String windowDaysText,
        String country,
        String exposure,
        String interestRateText,
        String statusLabel) {}
