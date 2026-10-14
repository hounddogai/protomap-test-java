package com.acme.finance.credit.collateral.collateralcycle;

/** How screens and exports show a adaptive collateral claim. */
public record AdaptiveCollateralClaimView(
        String code,
        String title,
        String fiscalPeriodText,
        String windowDays,
        String statusLabel) {}
