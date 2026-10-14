package com.acme.finance.revrec.performanceobligation.ledger;

/** How screens and exports show a performance obligation ledger. */
public record PerformanceObligationLedgerView(
        String code,
        String name,
        String title,
        String segmentText,
        String notes,
        String quantityText,
        String statusLabel) {}
