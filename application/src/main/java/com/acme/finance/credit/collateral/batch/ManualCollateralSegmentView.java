package com.acme.finance.credit.collateral.batch;

/** How screens and exports show a manual collateral segment. */
public record ManualCollateralSegmentView(
        String code,
        String titleText,
        String limit,
        String graceDays,
        String invoiceRefText,
        String capacity,
        String costCenter,
        String statusLabel) {}
