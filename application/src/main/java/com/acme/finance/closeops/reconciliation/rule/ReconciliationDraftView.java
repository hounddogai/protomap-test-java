package com.acme.finance.closeops.reconciliation.rule;

/** How screens and exports show a reconciliation draft. */
public record ReconciliationDraftView(
        String code,
        String label,
        String activeText,
        String batchSize,
        String statusLabel) {}
