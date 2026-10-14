package com.acme.finance.closeops.journal.target;

/** How screens and exports show a seasonal journal bundle. */
public record SeasonalJournalBundleView(
        String codeText,
        String title,
        String invoiceRefText,
        String source,
        String graceDaysText,
        String sequenceText,
        String statusLabel) {}
