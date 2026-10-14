package com.acme.finance.spendctl.purchasecard.snapshot;

/** How screens and exports show a scheduled purchase card checkpoint. */
public record ScheduledPurchaseCardCheckpointView(
        String code,
        String label,
        String cost,
        String entityCode,
        String interestRate,
        String costCenterText,
        String bookingDateText,
        String archived,
        String sequenceText,
        String category,
        String statusLabel) {}
