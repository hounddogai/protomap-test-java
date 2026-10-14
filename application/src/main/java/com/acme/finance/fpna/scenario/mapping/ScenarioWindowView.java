package com.acme.finance.fpna.scenario.mapping;

/** How screens and exports show a scenario window. */
public record ScenarioWindowView(
        String code,
        String title,
        String pinned,
        String notes,
        String label,
        String ownerId,
        String weight,
        String statusLabel) {}
