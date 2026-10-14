package com.acme.finance.credit.collateral.cycle;

/** How screens and exports show a seasonal collateral cycle. */
public record SeasonalCollateralCycleView(
        String codeText,
        String label,
        String entityCode,
        String descriptionText,
        String exposureText,
        String statusLabel) {}
