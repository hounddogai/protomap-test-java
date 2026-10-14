package com.acme.finance.revrec.performanceobligation.obligationentry;

/** How screens and exports show a fallback performance obligation entry. */
public record FallbackPerformanceObligationEntryView(
        String code,
        String label,
        String phone,
        String regionText,
        String attempts,
        String margin,
        String exposure,
        String statusLabel) {}
