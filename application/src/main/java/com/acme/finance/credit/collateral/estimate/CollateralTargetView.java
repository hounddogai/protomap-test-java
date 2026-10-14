package com.acme.finance.credit.collateral.estimate;

/** How screens and exports show a collateral target. */
public record CollateralTargetView(
        String code,
        String titleText,
        String visible,
        String version,
        String startsAt,
        String description,
        String budget,
        String statusLabel) {}
