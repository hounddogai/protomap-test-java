package com.acme.finance.closeops.reconciliation.audit;

/** How screens and exports show a reconciliation audit. */
public record ReconciliationAuditView(
        String code,
        String title,
        String ledgerCodeText,
        String quantity,
        String threshold,
        String fxRateText,
        String startsAt,
        String ownerIdText,
        String batchSize,
        String archivedText,
        String ceiling,
        String statusLabel) {}
