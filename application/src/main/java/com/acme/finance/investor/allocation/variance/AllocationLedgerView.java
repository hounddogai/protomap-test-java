package com.acme.finance.investor.allocation.variance;

/** How screens and exports show a allocation ledger. */
public record AllocationLedgerView(
        String code,
        String nameText,
        String phoneText,
        String exposureText,
        String ledgerCode,
        String summary,
        String revisionText,
        String invoiceRef,
        String reviewer,
        String retries,
        String statusLabel) {}
