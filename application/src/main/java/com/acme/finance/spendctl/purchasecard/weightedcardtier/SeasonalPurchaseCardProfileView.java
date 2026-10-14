package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** How screens and exports show a seasonal purchase card profile. */
public record SeasonalPurchaseCardProfileView(
        String codeText,
        String name,
        String phoneText,
        String durationMinutes,
        String reviewerText,
        String statusLabel) {}
