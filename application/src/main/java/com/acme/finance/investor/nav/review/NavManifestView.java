package com.acme.finance.investor.nav.review;

/** How screens and exports show a nav manifest. */
public record NavManifestView(
        String code,
        String title,
        String updatedAt,
        String startsAt,
        String ledgerCode,
        String category,
        String thresholdText,
        String statusLabel) {}
