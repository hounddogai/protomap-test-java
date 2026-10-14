package com.acme.finance.credit.collateral.collateralthreshold;

/** How screens and exports show a batched collateral baseline. */
public record BatchedCollateralBaselineView(
        String code,
        String title,
        String budget,
        String ceiling,
        String externalRef,
        String channel,
        String glAccountText,
        String statusLabel) {}
