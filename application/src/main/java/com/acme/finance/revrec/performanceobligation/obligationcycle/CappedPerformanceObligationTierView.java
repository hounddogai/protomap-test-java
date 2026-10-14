package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** How screens and exports show a capped performance obligation tier. */
public record CappedPerformanceObligationTierView(
        String code,
        String label,
        String maximumText,
        String valueDate,
        String summary,
        String startsAtText,
        String invoiceRefText,
        String exposure,
        String contactEmailText,
        String budgetText,
        String statusLabel) {}
