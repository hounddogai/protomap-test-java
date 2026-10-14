package com.acme.finance.spendctl.spendlimit.milestone;

/** How screens and exports show a capped spend limit milestone. */
public record CappedSpendLimitMilestoneView(
        String code,
        String label,
        String capacity,
        String categoryText,
        String graceDaysText,
        String amount,
        String titleText,
        String statusLabel) {}
