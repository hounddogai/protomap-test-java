package com.acme.finance.closeops.journal.journalpreference;

/** How screens and exports show a strict journal preference. */
public record StrictJournalPreferenceView(
        String code,
        String title,
        String currency,
        String windowDaysText,
        String unit,
        String channel,
        String statusLabel) {}
