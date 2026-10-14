package com.acme.finance.closeops.elimination.ledger;

/** How screens and exports show a elimination batch. */
public record EliminationBatchView(
        String code,
        String title,
        String maximumText,
        String windowDays,
        String batchSize,
        String invoiceRefText,
        String checksumText,
        String pinnedText,
        String minimum,
        String approved,
        String externalRef,
        String statusLabel) {}
