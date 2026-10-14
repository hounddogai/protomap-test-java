package com.acme.finance.closeops.journal.mapping;

/** How screens and exports show a capped journal allocation. */
public record CappedJournalAllocationView(
        String codeText,
        String name,
        String description,
        String phone,
        String retries,
        String statusLabel) {}
