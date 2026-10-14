package com.acme.finance.investor.distribution.profile;

/** How screens and exports show a adaptive distribution checkpoint. */
public record AdaptiveDistributionCheckpointView(
        String code,
        String titleText,
        String score,
        String category,
        String fxRateText,
        String checksum,
        String ceiling,
        String versionText,
        String graceDays,
        String taxRate,
        String weightText,
        String statusLabel) {}
