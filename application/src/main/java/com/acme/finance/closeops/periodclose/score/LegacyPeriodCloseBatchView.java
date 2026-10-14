package com.acme.finance.closeops.periodclose.score;

/** How screens and exports show a legacy period close batch. */
public record LegacyPeriodCloseBatchView(
        String code,
        String name,
        String category,
        String budget,
        String sequenceText,
        String contactEmail,
        String updatedAtText,
        String bookingDate,
        String timezoneText,
        String label,
        String statusLabel) {}
