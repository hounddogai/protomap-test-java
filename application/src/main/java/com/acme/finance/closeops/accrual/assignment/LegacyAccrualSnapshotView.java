package com.acme.finance.closeops.accrual.assignment;

/** How screens and exports show a legacy accrual snapshot. */
public record LegacyAccrualSnapshotView(
        String code,
        String label,
        String fxRate,
        String reviewer,
        String discountText,
        String statusLabel) {}
