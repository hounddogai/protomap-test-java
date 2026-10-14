package com.acme.finance.fpna.scenario.variance;

/** How screens and exports show a seasonal scenario snapshot. */
public record SeasonalScenarioSnapshotView(
        String codeText,
        String name,
        String windowDays,
        String cost,
        String batchSizeText,
        String counterparty,
        String ratioText,
        String approvalLimit,
        String ownerId,
        String statusLabel) {}
