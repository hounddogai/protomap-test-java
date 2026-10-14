package com.acme.finance.revrec.performanceobligation.budget;

/** How screens and exports show a fallback performance obligation exception. */
public record FallbackPerformanceObligationExceptionView(
        String code,
        String name,
        String priority,
        String principalText,
        String taxRateText,
        String statusLabel) {}
