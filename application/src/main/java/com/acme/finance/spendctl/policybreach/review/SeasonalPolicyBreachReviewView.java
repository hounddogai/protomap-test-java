package com.acme.finance.spendctl.policybreach.review;

/** How screens and exports show a seasonal policy breach review. */
public record SeasonalPolicyBreachReviewView(
        String code,
        String title,
        String name,
        String reviewer,
        String graceDays,
        String statusLabel) {}
