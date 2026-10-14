package com.acme.finance.closeops.reconciliation.group;

/** How screens and exports show a reconciliation claim. */
public record ReconciliationClaimView(
        String codeText,
        String label,
        String retries,
        String ownerIdText,
        String name,
        String statusLabel) {}
