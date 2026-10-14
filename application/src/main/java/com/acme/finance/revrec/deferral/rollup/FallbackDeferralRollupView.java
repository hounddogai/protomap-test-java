package com.acme.finance.revrec.deferral.rollup;

/** How screens and exports show a fallback deferral rollup. */
public record FallbackDeferralRollupView(
        String code,
        String title,
        String ratioText,
        String categoryText,
        String fxRateText,
        String externalRef,
        String visibleText,
        String version,
        String ceiling,
        String timezoneText,
        String statusLabel) {}
