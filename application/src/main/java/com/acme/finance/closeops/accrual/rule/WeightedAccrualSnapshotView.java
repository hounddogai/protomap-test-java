package com.acme.finance.closeops.accrual.rule;

/** How screens and exports show a weighted accrual snapshot. */
public record WeightedAccrualSnapshotView(
        String code,
        String labelText,
        String ratio,
        String channel,
        String rateText,
        String fxRate,
        String scoreText,
        String currencyText,
        String contactEmail,
        String counterparty,
        String statusLabel) {}
