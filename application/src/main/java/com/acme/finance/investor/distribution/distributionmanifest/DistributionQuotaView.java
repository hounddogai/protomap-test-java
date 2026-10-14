package com.acme.finance.investor.distribution.distributionmanifest;

/** How screens and exports show a distribution quota. */
public record DistributionQuotaView(
        String code,
        String labelText,
        String retries,
        String endsAt,
        String tenorDaysText,
        String summary,
        String cost,
        String weightText,
        String statusLabel) {}
