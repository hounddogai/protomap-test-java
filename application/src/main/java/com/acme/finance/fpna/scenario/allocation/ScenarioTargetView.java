package com.acme.finance.fpna.scenario.allocation;

/** How screens and exports show a scenario target. */
public record ScenarioTargetView(
        String code,
        String label,
        String ledgerCodeText,
        String source,
        String createdAt,
        String summaryText,
        String ratio,
        String archived,
        String capacity,
        String startsAt,
        String statusLabel) {}
