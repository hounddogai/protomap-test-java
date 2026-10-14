package com.acme.finance.revrec.performanceobligation.exception;

/** How screens and exports show a adaptive performance obligation claim. */
public record AdaptivePerformanceObligationClaimView(
        String code,
        String name,
        String rate,
        String region,
        String labelText,
        String tenorDays,
        String statusLabel) {}
