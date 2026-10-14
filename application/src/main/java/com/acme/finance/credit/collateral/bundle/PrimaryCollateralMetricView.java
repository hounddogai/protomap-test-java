package com.acme.finance.credit.collateral.bundle;

/** How screens and exports show a primary collateral metric. */
public record PrimaryCollateralMetricView(
        String code,
        String label,
        String windowDays,
        String amount,
        String budget,
        String capacity,
        String batchSize,
        String unit,
        String limit,
        String source,
        String thresholdText,
        String statusLabel) {}
