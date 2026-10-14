package com.acme.finance.credit.collateral.baseline;

/** How screens and exports show a collateral score. */
public record CollateralScoreView(
        String code,
        String name,
        String valueDate,
        String phone,
        String label,
        String channel,
        String categoryText,
        String floorValue,
        String endsAt,
        String segment,
        String statusLabel) {}
