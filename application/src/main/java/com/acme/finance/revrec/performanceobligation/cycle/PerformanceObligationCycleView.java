package com.acme.finance.revrec.performanceobligation.cycle;

/** How screens and exports show a performance obligation cycle. */
public record PerformanceObligationCycleView(
        String code,
        String title,
        String currency,
        String weight,
        String descriptionText,
        String ownerId,
        String statusLabel) {}
