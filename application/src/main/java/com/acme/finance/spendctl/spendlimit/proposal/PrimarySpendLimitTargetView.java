package com.acme.finance.spendctl.spendlimit.proposal;

/** How screens and exports show a primary spend limit target. */
public record PrimarySpendLimitTargetView(
        String code,
        String title,
        String budget,
        String visible,
        String country,
        String interestRate,
        String statusLabel) {}
