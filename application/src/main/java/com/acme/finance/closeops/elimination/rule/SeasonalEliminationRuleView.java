package com.acme.finance.closeops.elimination.rule;

/** How screens and exports show a seasonal elimination rule. */
public record SeasonalEliminationRuleView(
        String code,
        String title,
        String interestRate,
        String label,
        String fiscalPeriod,
        String limit,
        String statusLabel) {}
