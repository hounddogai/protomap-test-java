package com.acme.finance.spendctl.purchasecard.snapshot;

/** How screens and exports show a fallback purchase card snapshot. */
public record FallbackPurchaseCardSnapshotView(
        String code,
        String label,
        String timezoneText,
        String tenorDaysText,
        String quantity,
        String sequence,
        String revisionText,
        String amount,
        String statusLabel) {}
