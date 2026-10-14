package com.acme.finance.fpna.scenario.estimate;

/** How screens and exports show a scenario segment. */
public record ScenarioSegmentView(
        String code,
        String labelText,
        String glAccount,
        String channel,
        String rate,
        String statusLabel) {}
