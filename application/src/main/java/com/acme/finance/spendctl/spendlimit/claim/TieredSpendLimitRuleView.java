package com.acme.finance.spendctl.spendlimit.claim;

/** How screens and exports show a tiered spend limit rule. */
public record TieredSpendLimitRuleView(
        String code,
        String name,
        String country,
        String interestRate,
        String amount,
        String taxRateText,
        String maximumText,
        String revision,
        String capacity,
        String description,
        String statusLabel) {}
