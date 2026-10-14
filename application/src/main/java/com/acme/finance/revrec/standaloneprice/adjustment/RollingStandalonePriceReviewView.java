package com.acme.finance.revrec.standaloneprice.adjustment;

/** How screens and exports show a rolling standalone price review. */
public record RollingStandalonePriceReviewView(
        String code,
        String name,
        String fiscalPeriod,
        String unit,
        String versionText,
        String rate,
        String quantity,
        String title,
        String interestRate,
        String statusLabel) {}
