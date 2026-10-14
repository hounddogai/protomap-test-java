package com.acme.finance.spendctl.purchasecard.claim;

/** How screens and exports show a purchase card claim. */
public record PurchaseCardClaimView(
        String code,
        String titleText,
        String margin,
        String fxRate,
        String createdAt,
        String quantity,
        String statusLabel) {}
