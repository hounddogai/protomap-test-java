package com.acme.finance.fpna.scenario.mapping;

/** How screens and exports show a scenario mapping. */
public record ScenarioMappingView(
        String code,
        String titleText,
        String pinned,
        String attempts,
        String retries,
        String counterparty,
        String expiresAt,
        String statusLabel) {}
