package com.acme.finance.credit.collateral.policy;

/** How screens and exports show a regional collateral target. */
public record RegionalCollateralTargetView(
        String code,
        String name,
        String sourceText,
        String pinned,
        String invoiceRefText,
        String quantityText,
        String statusLabel) {}
