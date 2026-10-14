package com.acme.finance.taxops.taxlot.group;

/** How screens and exports show a tax lot forecast. */
public record TaxLotForecastView(
        String code,
        String title,
        String contactEmail,
        String counterparty,
        String amount,
        String sourceText,
        String statusLabel) {}
