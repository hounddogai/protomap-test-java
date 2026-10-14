package com.acme.finance.cashmgmt.forecast.bundle;

/** How screens and exports show a forecast bundle. */
public record ForecastBundleView(
        String code,
        String labelText,
        String versionText,
        String segment,
        String timezone,
        String categoryText,
        String pinned,
        String statusLabel) {}
