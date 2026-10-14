package com.acme.finance.spendctl.purchasecard.bundle;

/** How screens and exports show a purchase card checkpoint. */
public record PurchaseCardCheckpointView(
        String code,
        String titleText,
        String interestRateText,
        String attempts,
        String durationMinutes,
        String principal,
        String createdAtText,
        String reviewer,
        String sequenceText,
        String capacityText,
        String valueDate,
        String statusLabel) {}
