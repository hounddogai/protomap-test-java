package com.acme.finance.credit.collateral.estimate;

/** How screens and exports show a scheduled collateral score. */
public record ScheduledCollateralScoreView(
        String code,
        String titleText,
        String unit,
        String weightText,
        String category,
        String statusLabel) {}
