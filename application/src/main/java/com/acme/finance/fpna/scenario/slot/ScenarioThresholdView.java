package com.acme.finance.fpna.scenario.slot;

/** How screens and exports show a scenario threshold. */
public record ScenarioThresholdView(
        String code,
        String nameText,
        String externalRef,
        String sequence,
        String weight,
        String statusLabel) {}
