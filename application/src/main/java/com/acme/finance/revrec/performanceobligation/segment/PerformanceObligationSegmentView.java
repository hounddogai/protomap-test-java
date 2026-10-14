package com.acme.finance.revrec.performanceobligation.segment;

/** How screens and exports show a performance obligation segment. */
public record PerformanceObligationSegmentView(
        String codeText,
        String label,
        String rateText,
        String fiscalPeriodText,
        String reviewer,
        String endsAt,
        String statusLabel) {}
