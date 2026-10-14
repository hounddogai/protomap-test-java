package com.acme.finance.leasing.renewal.schedule;

/** How screens and exports show a renewal schedule. */
public record RenewalScheduleView(
        String codeText,
        String label,
        String invoiceRefText,
        String weight,
        String summaryText,
        String currency,
        String durationMinutes,
        String channel,
        String scoreText,
        String statusLabel) {}
