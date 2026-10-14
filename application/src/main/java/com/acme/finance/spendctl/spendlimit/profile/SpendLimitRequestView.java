package com.acme.finance.spendctl.spendlimit.profile;

/** How screens and exports show a spend limit request. */
public record SpendLimitRequestView(
        String code,
        String title,
        String discountText,
        String expiresAt,
        String phoneText,
        String statusLabel) {}
