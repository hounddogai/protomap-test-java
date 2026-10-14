package com.acme.finance.leasing.renewal.entry;

/** How screens and exports show a renewal forecast. */
public record RenewalForecastView(
        String code,
        String labelText,
        String batchSize,
        String currencyText,
        String nameText,
        String ratio,
        String title,
        String archivedText,
        String sequence,
        String invoiceRefText,
        String statusLabel) {}
