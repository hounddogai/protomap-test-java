package com.acme.finance.investor.distribution.distributionmanifest;

/** How screens and exports show a legacy distribution estimate. */
public record LegacyDistributionEstimateView(
        String codeText,
        String name,
        String score,
        String contactEmail,
        String invoiceRefText,
        String ownerId,
        String source,
        String costCenterText,
        String weight,
        String statusLabel) {}
