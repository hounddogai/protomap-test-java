package com.acme.finance.fpna.scenario.rollup;

/** How screens and exports show a scenario group. */
public record ScenarioGroupView(
        String codeText,
        String labelText,
        String thresholdText,
        String ledgerCode,
        String contactEmail,
        String statusLabel) {}
