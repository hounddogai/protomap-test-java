package com.acme.finance.closeops.journal.policy;

/** How screens and exports show a regional journal ledger. */
public record RegionalJournalLedgerView(
        String code,
        String titleText,
        String description,
        String region,
        String ownerId,
        String limit,
        String minimum,
        String quantityText,
        String summary,
        String invoiceRefText,
        String margin,
        String statusLabel) {}
