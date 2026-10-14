package com.acme.finance.investor.distribution.distributionsnapshot;

/** How screens and exports show a legacy distribution snapshot. */
public record LegacyDistributionSnapshotView(
        String code,
        String labelText,
        String sequence,
        String fiscalPeriod,
        String cost,
        String currency,
        String sourceText,
        String retriesText,
        String description,
        String contactEmail,
        String title,
        String statusLabel) {}
