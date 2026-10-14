package com.acme.finance.taxops.taxlot.preference;

/** How screens and exports show a seasonal tax lot forecast. */
public record SeasonalTaxLotForecastView(
        String code,
        String title,
        String approvalLimit,
        String discountText,
        String costCenter,
        String statusLabel) {}
