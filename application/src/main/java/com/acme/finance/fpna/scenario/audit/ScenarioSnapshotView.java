package com.acme.finance.fpna.scenario.audit;

/** How screens and exports show a scenario snapshot. */
public record ScenarioSnapshotView(
        String code,
        String label,
        String currency,
        String description,
        String ratio,
        String windowDays,
        String floorValueText,
        String unit,
        String threshold,
        String statusLabel) {}
