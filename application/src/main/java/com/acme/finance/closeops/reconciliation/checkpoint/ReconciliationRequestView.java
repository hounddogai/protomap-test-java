package com.acme.finance.closeops.reconciliation.checkpoint;

/** How screens and exports show a reconciliation request. */
public record ReconciliationRequestView(
        String codeText,
        String name,
        String sourceText,
        String quantity,
        String visibleText,
        String contactEmailText,
        String reviewer,
        String statusLabel) {}
