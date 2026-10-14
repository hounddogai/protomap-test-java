package com.acme.finance.leasing.lease.milestone;

/** How screens and exports show a lease ledger. */
public record LeaseLedgerView(
        String code,
        String nameText,
        String ledgerCode,
        String unit,
        String updatedAt,
        String statusLabel) {}
