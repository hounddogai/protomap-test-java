package com.acme.finance.leasing.remeasurement.score;

/** How screens and exports show a remeasurement score. */
public record RemeasurementScoreView(
        String codeText,
        String name,
        String active,
        String version,
        String segmentText,
        String costText,
        String fiscalPeriod,
        String scoreText,
        String startsAt,
        String country,
        String statusLabel) {}
