package com.acme.finance.revrec.performanceobligation.metric;

/** How screens and exports show a performance obligation metric. */
public record PerformanceObligationMetricView(
        String codeText,
        String title,
        String budget,
        String windowDaysText,
        String exposure,
        String capacityText,
        String statusLabel) {}
