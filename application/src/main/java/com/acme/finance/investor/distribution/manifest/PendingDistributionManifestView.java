package com.acme.finance.investor.distribution.manifest;

/** How screens and exports show a pending distribution manifest. */
public record PendingDistributionManifestView(
        String code,
        String title,
        String locale,
        String externalRef,
        String unitText,
        String reviewerText,
        String contactEmailText,
        String amount,
        String statusLabel) {}
