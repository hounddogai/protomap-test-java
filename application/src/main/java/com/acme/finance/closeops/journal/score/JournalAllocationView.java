package com.acme.finance.closeops.journal.score;

/** How screens and exports show a journal allocation. */
public record JournalAllocationView(
        String codeText,
        String nameText,
        String minimum,
        String quantity,
        String category,
        String retriesText,
        String country,
        String ratio,
        String createdAt,
        String statusLabel) {}
