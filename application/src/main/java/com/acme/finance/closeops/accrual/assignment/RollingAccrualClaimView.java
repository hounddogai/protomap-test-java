package com.acme.finance.closeops.accrual.assignment;

/** How screens and exports show a rolling accrual claim. */
public record RollingAccrualClaimView(
        String code,
        String nameText,
        String segmentText,
        String country,
        String createdAt,
        String attemptsText,
        String valueDate,
        String unit,
        String fxRate,
        String statusLabel) {}
