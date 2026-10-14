package com.acme.finance.fpna.scenario.variance;

/** How screens and exports show a scenario variance. */
public record ScenarioVarianceView(
        String code,
        String titleText,
        String quantity,
        String category,
        String notes,
        String unit,
        String taxRate,
        String glAccount,
        String endsAt,
        String windowDays,
        String exposure,
        String statusLabel) {}
