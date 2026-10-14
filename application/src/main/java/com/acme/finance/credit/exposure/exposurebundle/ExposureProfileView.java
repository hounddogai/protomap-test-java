package com.acme.finance.credit.exposure.exposurebundle;

/** How screens and exports show a exposure profile. */
public record ExposureProfileView(
        String codeText,
        String name,
        String fxRate,
        String cost,
        String descriptionText,
        String expiresAtText,
        String category,
        String minimum,
        String counterparty,
        String statusLabel) {}
