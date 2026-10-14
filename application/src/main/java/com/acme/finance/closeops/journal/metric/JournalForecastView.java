package com.acme.finance.closeops.journal.metric;

/** How screens and exports show a journal forecast. */
public record JournalForecastView(
        String code,
        String name,
        String region,
        String active,
        String versionText,
        String batchSizeText,
        String statusLabel) {}
