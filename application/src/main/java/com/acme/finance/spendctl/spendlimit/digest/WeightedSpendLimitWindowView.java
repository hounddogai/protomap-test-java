package com.acme.finance.spendctl.spendlimit.digest;

/** How screens and exports show a weighted spend limit window. */
public record WeightedSpendLimitWindowView(
        String code,
        String labelText,
        String ledgerCode,
        String expiresAtText,
        String notes,
        String statusLabel) {}
