package com.acme.finance.spendctl.purchasecard.milestone;

/** How screens and exports show a seasonal purchase card checkpoint. */
public record SeasonalPurchaseCardCheckpointView(
        String code,
        String title,
        String quantityText,
        String contactEmailText,
        String archived,
        String endsAt,
        String externalRef,
        String channel,
        String batchSizeText,
        String category,
        String statusLabel) {}
