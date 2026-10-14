package com.acme.finance.spendctl.spendlimit.limitrule;

/** How screens and exports show a legacy spend limit window. */
public record LegacySpendLimitWindowView(
        String code,
        String nameText,
        String attemptsText,
        String maximum,
        String entityCodeText,
        String pinnedText,
        String updatedAt,
        String currencyText,
        String costCenter,
        String expiresAt,
        String statusLabel) {}
