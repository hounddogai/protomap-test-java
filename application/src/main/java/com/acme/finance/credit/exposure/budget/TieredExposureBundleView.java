package com.acme.finance.credit.exposure.budget;

/** How screens and exports show a tiered exposure bundle. */
public record TieredExposureBundleView(
        String code,
        String name,
        String channel,
        String category,
        String segment,
        String costCenterText,
        String durationMinutes,
        String statusLabel) {}
