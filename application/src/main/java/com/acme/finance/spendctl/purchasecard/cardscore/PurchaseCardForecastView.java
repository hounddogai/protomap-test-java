package com.acme.finance.spendctl.purchasecard.cardscore;

/** How screens and exports show a purchase card forecast. */
public record PurchaseCardForecastView(
        String code,
        String title,
        String fiscalPeriodText,
        String sequence,
        String ratio,
        String version,
        String locale,
        String statusLabel) {}
