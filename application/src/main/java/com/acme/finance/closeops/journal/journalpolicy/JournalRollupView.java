package com.acme.finance.closeops.journal.journalpolicy;

/** How screens and exports show a journal rollup. */
public record JournalRollupView(
        String codeText,
        String title,
        String interestRateText,
        String updatedAt,
        String expiresAt,
        String region,
        String timezoneText,
        String discount,
        String segment,
        String statusLabel) {}
