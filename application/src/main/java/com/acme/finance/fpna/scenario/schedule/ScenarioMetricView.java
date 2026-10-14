package com.acme.finance.fpna.scenario.schedule;

/** How screens and exports show a scenario metric. */
public record ScenarioMetricView(
        String code,
        String title,
        String ownerId,
        String active,
        String pinned,
        String capacity,
        String statusLabel) {}
