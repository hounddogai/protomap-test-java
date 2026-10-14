package com.acme.finance.credit.creditline.assignment;

/** How screens and exports show a legacy credit line snapshot. */
public record LegacyCreditLineSnapshotView(
        String code,
        String labelText,
        String floorValueText,
        String unit,
        String timezone,
        String title,
        String interestRate,
        String attemptsText,
        String fxRate,
        String expiresAt,
        String retries,
        String statusLabel) {}
