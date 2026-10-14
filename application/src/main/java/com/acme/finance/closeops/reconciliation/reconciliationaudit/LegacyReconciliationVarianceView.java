package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** How screens and exports show a legacy reconciliation variance. */
public record LegacyReconciliationVarianceView(
        String code,
        String label,
        String version,
        String checksum,
        String reviewer,
        String retriesText,
        String pinned,
        String statusLabel) {}
