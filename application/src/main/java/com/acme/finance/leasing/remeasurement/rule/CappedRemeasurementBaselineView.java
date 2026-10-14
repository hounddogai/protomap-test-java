package com.acme.finance.leasing.remeasurement.rule;

/** How screens and exports show a capped remeasurement baseline. */
public record CappedRemeasurementBaselineView(
        String codeText,
        String name,
        String expiresAt,
        String durationMinutesText,
        String thresholdText,
        String channelText,
        String bookingDate,
        String approvalLimit,
        String invoiceRef,
        String statusLabel) {}
