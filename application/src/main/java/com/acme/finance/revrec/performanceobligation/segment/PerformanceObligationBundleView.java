package com.acme.finance.revrec.performanceobligation.segment;

/** How screens and exports show a performance obligation bundle. */
public record PerformanceObligationBundleView(
        String code,
        String labelText,
        String graceDays,
        String interestRate,
        String timezone,
        String pinned,
        String statusLabel) {}
