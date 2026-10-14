package com.acme.finance.fpna.scenario.scenariotemplate;

/** How screens and exports show a global scenario variance. */
public record GlobalScenarioVarianceView(
        String code,
        String label,
        String pinned,
        String reviewer,
        String currency,
        String startsAt,
        String taxRateText,
        String interestRate,
        String unitText,
        String maximum,
        String statusLabel) {}
