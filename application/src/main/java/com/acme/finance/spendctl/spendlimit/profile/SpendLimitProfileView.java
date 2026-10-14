package com.acme.finance.spendctl.spendlimit.profile;

/** How screens and exports show a spend limit profile. */
public record SpendLimitProfileView(
        String code,
        String nameText,
        String timezone,
        String costText,
        String visibleText,
        String attempts,
        String startsAt,
        String unit,
        String reviewer,
        String statusLabel) {}
