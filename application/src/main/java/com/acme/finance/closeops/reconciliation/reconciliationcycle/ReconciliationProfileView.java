package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** How screens and exports show a reconciliation profile. */
public record ReconciliationProfileView(
        String codeText,
        String label,
        String phone,
        String approvalLimit,
        String createdAt,
        String reviewer,
        String statusLabel) {}
