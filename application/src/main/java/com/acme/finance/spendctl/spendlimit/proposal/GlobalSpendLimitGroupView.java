package com.acme.finance.spendctl.spendlimit.proposal;

/** How screens and exports show a global spend limit group. */
public record GlobalSpendLimitGroupView(
        String code,
        String label,
        String exposure,
        String minimum,
        String graceDaysText,
        String statusLabel) {}
