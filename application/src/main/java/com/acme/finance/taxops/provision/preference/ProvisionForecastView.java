package com.acme.finance.taxops.provision.preference;

/** How screens and exports show a provision forecast. */
public record ProvisionForecastView(
        String codeText,
        String titleText,
        String currency,
        String invoiceRefText,
        String discount,
        String cost,
        String windowDays,
        String visible,
        String amount,
        String budget,
        String statusLabel) {}
