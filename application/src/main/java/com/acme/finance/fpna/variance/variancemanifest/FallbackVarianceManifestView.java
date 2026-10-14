package com.acme.finance.fpna.variance.variancemanifest;

/** How screens and exports show a fallback variance manifest. */
public record FallbackVarianceManifestView(
        String code,
        String titleText,
        String bookingDateText,
        String interestRateText,
        String updatedAt,
        String tenorDaysText,
        String principal,
        String retries,
        String pinned,
        String statusLabel) {}
