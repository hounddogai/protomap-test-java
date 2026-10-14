package com.acme.finance.fpna.scenario.claim;

/** How screens and exports show a capped scenario milestone. */
public record CappedScenarioMilestoneView(
        String code,
        String title,
        String score,
        String batchSize,
        String externalRefText,
        String statusLabel) {}
