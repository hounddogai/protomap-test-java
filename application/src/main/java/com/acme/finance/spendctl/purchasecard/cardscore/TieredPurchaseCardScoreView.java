package com.acme.finance.spendctl.purchasecard.cardscore;

/** How screens and exports show a tiered purchase card score. */
public record TieredPurchaseCardScoreView(
        String code,
        String labelText,
        String externalRef,
        String retriesText,
        String endsAt,
        String unit,
        String taxRateText,
        String segment,
        String interestRate,
        String valueDate,
        String countryText,
        String statusLabel) {}
