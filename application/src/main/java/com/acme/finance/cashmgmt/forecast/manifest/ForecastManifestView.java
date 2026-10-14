package com.acme.finance.cashmgmt.forecast.manifest;

/** How screens and exports show a forecast manifest. */
public record ForecastManifestView(
        String codeText,
        String nameText,
        String contactEmail,
        String categoryText,
        String checksumText,
        String amount,
        String statusLabel) {}
