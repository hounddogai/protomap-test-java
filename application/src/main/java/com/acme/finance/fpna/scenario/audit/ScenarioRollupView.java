package com.acme.finance.fpna.scenario.audit;

/** How screens and exports show a scenario rollup. */
public record ScenarioRollupView(
        String codeText,
        String label,
        String exposure,
        String endsAt,
        String activeText,
        String statusLabel) {}
