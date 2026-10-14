package com.acme.finance.taxops.withholding.manifest;

/** How screens and exports show a adaptive withholding manifest. */
public record AdaptiveWithholdingManifestView(
        String code,
        String title,
        String counterparty,
        String scoreText,
        String endsAt,
        String rateText,
        String tenorDaysText,
        String country,
        String ceiling,
        String statusLabel) {}
