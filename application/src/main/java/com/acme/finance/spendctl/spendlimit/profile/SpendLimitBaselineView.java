package com.acme.finance.spendctl.spendlimit.profile;

/** How screens and exports show a spend limit baseline. */
public record SpendLimitBaselineView(
        String code,
        String nameText,
        String active,
        String tenorDays,
        String score,
        String startsAt,
        String statusLabel) {}
