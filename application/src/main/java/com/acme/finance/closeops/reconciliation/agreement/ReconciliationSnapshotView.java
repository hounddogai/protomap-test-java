package com.acme.finance.closeops.reconciliation.agreement;

/** How screens and exports show a reconciliation snapshot. */
public record ReconciliationSnapshotView(
        String codeText,
        String name,
        String versionText,
        String externalRef,
        String capacity,
        String retriesText,
        String unit,
        String source,
        String country,
        String statusLabel) {}
