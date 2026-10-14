package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** How screens and exports show a legacy performance obligation preference. */
public record LegacyPerformanceObligationPreferenceView(
        String code,
        String name,
        String ceiling,
        String discount,
        String capacity,
        String sourceText,
        String expiresAt,
        String versionText,
        String budget,
        String floorValue,
        String principal,
        String statusLabel) {}
