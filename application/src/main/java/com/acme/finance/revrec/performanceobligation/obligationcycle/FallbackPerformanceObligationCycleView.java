package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** How screens and exports show a fallback performance obligation cycle. */
public record FallbackPerformanceObligationCycleView(
        String codeText,
        String titleText,
        String capacity,
        String amountText,
        String principalText,
        String statusLabel) {}
