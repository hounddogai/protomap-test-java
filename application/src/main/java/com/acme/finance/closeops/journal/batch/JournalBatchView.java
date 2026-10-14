package com.acme.finance.closeops.journal.batch;

/** How screens and exports show a journal batch. */
public record JournalBatchView(
        String code,
        String title,
        String batchSize,
        String updatedAtText,
        String notesText,
        String score,
        String statusLabel) {}
