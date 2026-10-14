package com.acme.finance.fpna.scenario.forecast;

/** How screens and exports show a adaptive scenario schedule. */
public record AdaptiveScenarioScheduleView(
        String codeText,
        String name,
        String glAccount,
        String contactEmailText,
        String country,
        String source,
        String locale,
        String fxRate,
        String phone,
        String statusLabel) {}
