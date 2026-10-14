package com.acme.finance.investor.distribution.snapshot;

/** How screens and exports show a tiered distribution budget. */
public record TieredDistributionBudgetView(
        String code,
        String name,
        String updatedAtText,
        String rateText,
        String windowDays,
        String statusLabel) {}
