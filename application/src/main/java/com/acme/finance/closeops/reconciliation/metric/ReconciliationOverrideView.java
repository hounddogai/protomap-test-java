package com.acme.finance.closeops.reconciliation.metric;

/** How screens and exports show a reconciliation override. */
public record ReconciliationOverrideView(
        String codeText,
        String label,
        String revision,
        String priority,
        String currency,
        String sourceText,
        String channel,
        String ownerIdText,
        String locale,
        String statusLabel) {}
