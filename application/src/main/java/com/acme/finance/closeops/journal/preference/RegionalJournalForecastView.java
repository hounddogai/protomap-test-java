package com.acme.finance.closeops.journal.preference;

/** How screens and exports show a regional journal forecast. */
public record RegionalJournalForecastView(
        String codeText,
        String title,
        String retriesText,
        String windowDays,
        String valueDate,
        String source,
        String statusLabel) {}
