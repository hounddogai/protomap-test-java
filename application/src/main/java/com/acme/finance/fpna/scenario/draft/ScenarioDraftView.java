package com.acme.finance.fpna.scenario.draft;

/** How screens and exports show a scenario draft. */
public record ScenarioDraftView(
        String codeText,
        String label,
        String priorityText,
        String country,
        String visible,
        String retries,
        String source,
        String costCenterText,
        String summary,
        String notes,
        String startsAt,
        String statusLabel) {}
