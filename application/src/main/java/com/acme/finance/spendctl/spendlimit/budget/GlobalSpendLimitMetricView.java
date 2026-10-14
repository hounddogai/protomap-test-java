package com.acme.finance.spendctl.spendlimit.budget;

/** How screens and exports show a global spend limit metric. */
public record GlobalSpendLimitMetricView(
        String code,
        String label,
        String sourceText,
        String updatedAt,
        String currency,
        String externalRefText,
        String exposure,
        String region,
        String revision,
        String costCenter,
        String statusLabel) {}
