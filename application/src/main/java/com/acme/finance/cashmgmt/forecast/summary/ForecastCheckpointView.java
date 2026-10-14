package com.acme.finance.cashmgmt.forecast.summary;

/** How screens and exports show a forecast checkpoint. */
public record ForecastCheckpointView(
        String code,
        String titleText,
        String localeText,
        String cost,
        String revision,
        String ownerIdText,
        String invoiceRefText,
        String source,
        String ledgerCode,
        String contactEmail,
        String statusLabel) {}
