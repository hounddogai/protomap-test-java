package com.acme.finance.fpna.driver.rule;

/** How screens and exports show a tiered driver baseline. */
public record TieredDriverBaselineView(
        String code,
        String label,
        String pinned,
        String summary,
        String durationMinutesText,
        String bookingDateText,
        String statusLabel) {}
