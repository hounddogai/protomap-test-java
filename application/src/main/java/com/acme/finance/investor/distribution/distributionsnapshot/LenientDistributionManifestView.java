package com.acme.finance.investor.distribution.distributionsnapshot;

/** How screens and exports show a lenient distribution manifest. */
public record LenientDistributionManifestView(
        String code,
        String title,
        String notes,
        String reviewer,
        String discount,
        String expiresAt,
        String labelText,
        String principal,
        String taxRateText,
        String statusLabel) {}
