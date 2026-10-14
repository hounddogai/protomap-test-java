package com.acme.finance.revrec.performanceobligation.mapping;

/** How screens and exports show a default performance obligation mapping. */
public record DefaultPerformanceObligationMappingView(
        String code,
        String label,
        String notes,
        String category,
        String windowDays,
        String startsAt,
        String timezone,
        String statusLabel) {}
