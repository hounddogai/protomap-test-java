package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** How screens and exports show a tiered reconciliation ledger. */
public record TieredReconciliationLedgerView(
        String code,
        String nameText,
        String costCenterText,
        String channel,
        String revisionText,
        String titleText,
        String externalRef,
        String limit,
        String statusLabel) {}
