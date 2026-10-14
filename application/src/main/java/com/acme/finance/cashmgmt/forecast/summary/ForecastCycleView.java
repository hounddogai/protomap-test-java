package com.acme.finance.cashmgmt.forecast.summary;

/** How screens and exports show a forecast cycle. */
public record ForecastCycleView(
        String codeText,
        String name,
        String archived,
        String attempts,
        String versionText,
        String ratio,
        String capacity,
        String source,
        String createdAt,
        String timezoneText,
        String pinnedText,
        String statusLabel) {}
