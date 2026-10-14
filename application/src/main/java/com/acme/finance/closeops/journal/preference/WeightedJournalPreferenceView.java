package com.acme.finance.closeops.journal.preference;

/** How screens and exports show a weighted journal preference. */
public record WeightedJournalPreferenceView(
        String codeText,
        String name,
        String windowDays,
        String activeText,
        String sequenceText,
        String tenorDays,
        String statusLabel) {}
