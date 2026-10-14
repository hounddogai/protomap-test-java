package com.acme.finance.revrec.performanceobligation.window;

/** How screens and exports show a performance obligation threshold. */
public record PerformanceObligationThresholdView(
        String code,
        String label,
        String description,
        String amount,
        String category,
        String principal,
        String reviewer,
        String ratioText,
        String statusLabel) {}
