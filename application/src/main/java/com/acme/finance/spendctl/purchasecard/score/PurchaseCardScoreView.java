package com.acme.finance.spendctl.purchasecard.score;

/** How screens and exports show a purchase card score. */
public record PurchaseCardScoreView(
        String code,
        String title,
        String description,
        String externalRef,
        String endsAt,
        String fiscalPeriod,
        String counterpartyText,
        String reviewerText,
        String pinnedText,
        String minimum,
        String maximum,
        String statusLabel) {}
