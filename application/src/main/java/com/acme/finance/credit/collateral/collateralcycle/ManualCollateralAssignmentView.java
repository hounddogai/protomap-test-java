package com.acme.finance.credit.collateral.collateralcycle;

/** How screens and exports show a manual collateral assignment. */
public record ManualCollateralAssignmentView(
        String code,
        String titleText,
        String category,
        String approvalLimit,
        String minimum,
        String statusLabel) {}
