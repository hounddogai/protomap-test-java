package com.acme.finance.taxops.filing.filingmanifest;

/** How screens and exports show a default filing manifest. */
public record DefaultFilingManifestView(
        String codeText,
        String nameText,
        String checksum,
        String expiresAtText,
        String rate,
        String unit,
        String windowDaysText,
        String statusLabel) {}
