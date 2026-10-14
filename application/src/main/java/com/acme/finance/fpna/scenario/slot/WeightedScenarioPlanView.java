package com.acme.finance.fpna.scenario.slot;

/** How screens and exports show a weighted scenario plan. */
public record WeightedScenarioPlanView(
        String code,
        String titleText,
        String expiresAt,
        String quantityText,
        String fxRate,
        String version,
        String summaryText,
        String contactEmail,
        String maximumText,
        String ownerId,
        String floorValueText,
        String statusLabel) {}
