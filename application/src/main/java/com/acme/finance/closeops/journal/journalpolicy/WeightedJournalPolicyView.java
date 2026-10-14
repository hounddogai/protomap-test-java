package com.acme.finance.closeops.journal.journalpolicy;

/** How screens and exports show a weighted journal policy. */
public record WeightedJournalPolicyView(
        String codeText,
        String title,
        String rate,
        String checksum,
        String valueDate,
        String statusLabel) {}
