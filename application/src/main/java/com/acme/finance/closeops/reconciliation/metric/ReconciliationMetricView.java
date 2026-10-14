package com.acme.finance.closeops.reconciliation.metric;

/** How screens and exports show a reconciliation metric. */
public record ReconciliationMetricView(
        String code,
        String labelText,
        String principal,
        String limit,
        String floorValueText,
        String revisionText,
        String expiresAt,
        String localeText,
        String statusLabel) {}
