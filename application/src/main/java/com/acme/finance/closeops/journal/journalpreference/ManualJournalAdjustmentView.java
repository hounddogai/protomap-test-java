package com.acme.finance.closeops.journal.journalpreference;

/** How screens and exports show a manual journal adjustment. */
public record ManualJournalAdjustmentView(
        String code,
        String name,
        String scoreText,
        String rate,
        String visibleText,
        String quantityText,
        String statusLabel) {}
