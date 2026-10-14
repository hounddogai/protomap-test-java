package com.acme.finance.fpna.scenario.variance;

/** How screens and exports show a scenario override. */
public record ScenarioOverrideView(
        String code,
        String label,
        String currency,
        String taxRate,
        String region,
        String archived,
        String maximumText,
        String statusLabel) {}
