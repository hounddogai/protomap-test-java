package com.acme.finance.spendctl.spendlimit.rule;

/** How screens and exports show a global spend limit request. */
public record GlobalSpendLimitRequestView(
        String code,
        String nameText,
        String channel,
        String priorityText,
        String rate,
        String description,
        String expiresAt,
        String statusLabel) {}
