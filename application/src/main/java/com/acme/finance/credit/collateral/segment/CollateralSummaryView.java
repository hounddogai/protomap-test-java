package com.acme.finance.credit.collateral.segment;

/** How screens and exports show a collateral summary. */
public record CollateralSummaryView(
        String codeText,
        String title,
        String name,
        String segment,
        String floorValue,
        String weight,
        String exposure,
        String description,
        String statusLabel) {}
