package com.acme.finance.closeops.reconciliation.agreement;

/** How screens and exports show a reconciliation tier. */
public record ReconciliationTierView(
        String code,
        String name,
        String maximum,
        String counterparty,
        String fxRate,
        String revision,
        String statusLabel) {}
