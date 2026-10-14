package com.acme.finance.closeops.reconciliation.group;

/** How screens and exports show a fallback reconciliation group. */
public record FallbackReconciliationGroupView(
        String code,
        String name,
        String checksum,
        String quantityText,
        String fxRate,
        String unitText,
        String statusLabel) {}
