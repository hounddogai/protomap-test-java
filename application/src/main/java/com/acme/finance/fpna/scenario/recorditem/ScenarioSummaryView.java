package com.acme.finance.fpna.scenario.recorditem;

/** How screens and exports show a scenario summary. */
public record ScenarioSummaryView(
        String codeText,
        String name,
        String exposure,
        String amountText,
        String limit,
        String fxRateText,
        String statusLabel) {}
