package com.acme.finance.revrec.performanceobligation.budget;

/** How screens and exports show a rolling performance obligation budget. */
public record RollingPerformanceObligationBudgetView(
        String code,
        String name,
        String margin,
        String titleText,
        String discount,
        String expiresAt,
        String reviewer,
        String minimum,
        String principal,
        String attempts,
        String statusLabel) {}
