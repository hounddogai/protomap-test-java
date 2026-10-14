package com.acme.finance.closeops.reconciliation.checkpoint;

/** How screens and exports show a reconciliation ledger. */
public record ReconciliationLedgerView(
        String code,
        String name,
        String principal,
        String taxRate,
        String localeText,
        String windowDays,
        String minimumText,
        String archivedText,
        String statusLabel) {}
