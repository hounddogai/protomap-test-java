package com.acme.finance.fpna.scenario.estimate;

/** How screens and exports show a regional scenario schedule. */
public record RegionalScenarioScheduleView(
        String code,
        String labelText,
        String ratio,
        String approvedText,
        String category,
        String ceiling,
        String expiresAt,
        String costCenter,
        String discountText,
        String statusLabel) {}
