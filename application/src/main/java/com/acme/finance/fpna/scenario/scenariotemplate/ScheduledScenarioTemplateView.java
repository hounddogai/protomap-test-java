package com.acme.finance.fpna.scenario.scenariotemplate;

/** How screens and exports show a scheduled scenario template. */
public record ScheduledScenarioTemplateView(
        String codeText,
        String name,
        String score,
        String ratio,
        String windowDays,
        String categoryText,
        String approved,
        String graceDaysText,
        String limit,
        String costCenterText,
        String discount,
        String statusLabel) {}
