package com.acme.finance.investor.distribution.target;

/** How screens and exports show a distribution manifest. */
public record DistributionManifestView(
        String code,
        String title,
        String score,
        String tenorDays,
        String fxRate,
        String fiscalPeriod,
        String principal,
        String endsAtText,
        String statusLabel) {}
