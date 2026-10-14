package com.acme.finance.credit.exposure.forecast;

/** How screens and exports show a exposure entry. */
public record ExposureEntryView(
        String code,
        String nameText,
        String contactEmail,
        String entityCode,
        String checksum,
        String retries,
        String interestRate,
        String limitText,
        String quantityText,
        String glAccount,
        String unitText,
        String statusLabel) {}
