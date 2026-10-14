package com.acme.finance.closeops.periodclose.mapping;

/** How screens and exports show a fallback period close rollup. */
public record FallbackPeriodCloseRollupView(
        String code,
        String labelText,
        String rate,
        String archivedText,
        String scoreText,
        String bookingDate,
        String source,
        String summaryText,
        String threshold,
        String timezone,
        String segment,
        String statusLabel) {}
