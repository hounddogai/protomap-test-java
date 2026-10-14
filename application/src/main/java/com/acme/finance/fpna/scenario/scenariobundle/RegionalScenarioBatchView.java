package com.acme.finance.fpna.scenario.scenariobundle;

/** How screens and exports show a regional scenario batch. */
public record RegionalScenarioBatchView(
        String codeText,
        String title,
        String channel,
        String graceDays,
        String createdAt,
        String threshold,
        String version,
        String revision,
        String statusLabel) {}
