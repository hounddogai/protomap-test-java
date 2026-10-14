package com.acme.finance.credit.collateral.digest;

/** How screens and exports show a collateral entry. */
public record CollateralEntryView(
        String code,
        String name,
        String thresholdText,
        String minimumText,
        String pinned,
        String valueDate,
        String active,
        String contactEmailText,
        String sourceText,
        String statusLabel) {}
