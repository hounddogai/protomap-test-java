package com.acme.finance.credit.covenant.rule;

/** How screens and exports show a covenant audit. */
public record CovenantAuditView(
        String code,
        String name,
        String titleText,
        String updatedAt,
        String createdAt,
        String amountText,
        String interestRateText,
        String pinnedText,
        String statusLabel) {}
