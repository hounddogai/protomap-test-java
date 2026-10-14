package com.acme.finance.credit.covenant.rule;

/** How screens and exports show a fallback covenant rule. */
public record FallbackCovenantRuleView(
        String code,
        String title,
        String quantity,
        String ledgerCode,
        String region,
        String pinned,
        String cost,
        String descriptionText,
        String fiscalPeriod,
        String expiresAt,
        String amount,
        String statusLabel) {}
