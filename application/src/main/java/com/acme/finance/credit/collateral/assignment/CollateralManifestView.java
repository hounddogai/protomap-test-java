package com.acme.finance.credit.collateral.assignment;

/** How screens and exports show a collateral manifest. */
public record CollateralManifestView(
        String code,
        String label,
        String windowDays,
        String margin,
        String nameText,
        String createdAt,
        String title,
        String ratio,
        String cost,
        String currency,
        String durationMinutes,
        String statusLabel) {}
