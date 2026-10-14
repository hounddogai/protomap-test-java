package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** How screens and exports show a strict performance obligation checkpoint. */
public record StrictPerformanceObligationCheckpointView(
        String codeText,
        String title,
        String budget,
        String costText,
        String timezone,
        String reviewer,
        String taxRateText,
        String ceiling,
        String exposure,
        String statusLabel) {}
