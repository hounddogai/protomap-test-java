package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** How screens and exports show a rolling remeasurement summary. */
public record RollingRemeasurementSummaryView(
        String codeText,
        String titleText,
        String fxRate,
        String budgetText,
        String endsAt,
        String version,
        String windowDaysText,
        String sourceText,
        String labelText,
        String batchSizeText,
        String statusLabel) {}
