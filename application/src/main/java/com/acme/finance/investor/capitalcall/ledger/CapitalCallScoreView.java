package com.acme.finance.investor.capitalcall.ledger;

/** How screens and exports show a capital call score. */
public record CapitalCallScoreView(
        String code,
        String title,
        String timezone,
        String threshold,
        String approved,
        String description,
        String unit,
        String active,
        String expiresAt,
        String checksumText,
        String fiscalPeriodText,
        String statusLabel) {}
