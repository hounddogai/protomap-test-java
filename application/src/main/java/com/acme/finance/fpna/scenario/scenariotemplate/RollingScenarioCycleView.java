package com.acme.finance.fpna.scenario.scenariotemplate;

/** How screens and exports show a rolling scenario cycle. */
public record RollingScenarioCycleView(
        String code,
        String name,
        String createdAt,
        String amount,
        String approvalLimit,
        String region,
        String thresholdText,
        String statusLabel) {}
