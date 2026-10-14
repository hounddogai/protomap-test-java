package com.acme.finance.spendctl.spendlimit.window;

/** How screens and exports show a spend limit group. */
public record SpendLimitGroupView(
        String code,
        String name,
        String interestRateText,
        String score,
        String limit,
        String currencyText,
        String statusLabel) {}
