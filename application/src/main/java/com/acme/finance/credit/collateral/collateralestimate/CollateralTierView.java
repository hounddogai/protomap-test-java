package com.acme.finance.credit.collateral.collateralestimate;

/** How screens and exports show a collateral tier. */
public record CollateralTierView(
        String code,
        String label,
        String updatedAt,
        String version,
        String region,
        String budgetText,
        String titleText,
        String timezone,
        String costCenter,
        String locale,
        String statusLabel) {}
