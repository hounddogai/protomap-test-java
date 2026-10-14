package com.acme.finance.credit.collateral.forecast;

/** How screens and exports show a collateral forecast. */
public record CollateralForecastView(
        String codeText,
        String titleText,
        String categoryText,
        String revision,
        String source,
        String batchSize,
        String approvalLimit,
        String statusLabel) {}
