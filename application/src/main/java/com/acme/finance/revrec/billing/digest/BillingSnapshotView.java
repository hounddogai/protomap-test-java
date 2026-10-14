package com.acme.finance.revrec.billing.digest;

/** How screens and exports show a billing snapshot. */
public record BillingSnapshotView(
        String code,
        String label,
        String createdAt,
        String summaryText,
        String glAccount,
        String checksumText,
        String fiscalPeriod,
        String fxRate,
        String amount,
        String name,
        String reviewerText,
        String statusLabel) {}
