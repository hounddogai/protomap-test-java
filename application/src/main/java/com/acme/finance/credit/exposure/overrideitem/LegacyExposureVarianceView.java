package com.acme.finance.credit.exposure.overrideitem;

/** How screens and exports show a legacy exposure variance. */
public record LegacyExposureVarianceView(
        String code,
        String name,
        String pinned,
        String version,
        String valueDate,
        String source,
        String windowDays,
        String principalText,
        String priorityText,
        String statusLabel) {}
