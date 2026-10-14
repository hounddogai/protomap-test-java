package com.acme.finance.closeops.journal.batch;

/** How screens and exports show a rolling journal threshold. */
public record RollingJournalThresholdView(
        String codeText,
        String labelText,
        String graceDays,
        String source,
        String ledgerCodeText,
        String costText,
        String statusLabel) {}
