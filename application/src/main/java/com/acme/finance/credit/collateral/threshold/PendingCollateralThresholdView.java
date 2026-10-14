package com.acme.finance.credit.collateral.threshold;

/** How screens and exports show a pending collateral threshold. */
public record PendingCollateralThresholdView(
        String code,
        String label,
        String attemptsText,
        String exposureText,
        String region,
        String capacity,
        String limit,
        String statusLabel) {}
