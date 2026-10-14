package com.acme.finance.revrec.performanceobligation.ledger;

/** How screens and exports show a performance obligation adjustment. */
public record PerformanceObligationAdjustmentView(
        String code,
        String label,
        String reviewer,
        String windowDays,
        String createdAt,
        String segment,
        String budget,
        String statusLabel) {}
