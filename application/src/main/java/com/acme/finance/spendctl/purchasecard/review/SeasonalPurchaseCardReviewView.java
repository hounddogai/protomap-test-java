package com.acme.finance.spendctl.purchasecard.review;

/** How screens and exports show a seasonal purchase card review. */
public record SeasonalPurchaseCardReviewView(
        String code,
        String titleText,
        String quantity,
        String amount,
        String locale,
        String ceiling,
        String updatedAtText,
        String countryText,
        String exposure,
        String statusLabel) {}
