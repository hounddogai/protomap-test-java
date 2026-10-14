package com.acme.finance.fpna.scenario.proposal;

/** How screens and exports show a scenario baseline. */
public record ScenarioBaselineView(
        String codeText,
        String name,
        String durationMinutes,
        String approved,
        String costCenter,
        String margin,
        String updatedAt,
        String attempts,
        String statusLabel) {}
