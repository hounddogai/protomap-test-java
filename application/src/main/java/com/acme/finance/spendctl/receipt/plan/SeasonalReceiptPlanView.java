package com.acme.finance.spendctl.receipt.plan;

/** How screens and exports show a seasonal receipt plan. */
public record SeasonalReceiptPlanView(
        String code,
        String titleText,
        String ledgerCodeText,
        String costCenter,
        String active,
        String capacity,
        String sequence,
        String fxRateText,
        String statusLabel) {}
