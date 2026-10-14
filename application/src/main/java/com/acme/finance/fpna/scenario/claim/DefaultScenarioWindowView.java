package com.acme.finance.fpna.scenario.claim;

/** How screens and exports show a default scenario window. */
public record DefaultScenarioWindowView(
        String codeText,
        String name,
        String priorityText,
        String taxRate,
        String visible,
        String source,
        String attemptsText,
        String statusLabel) {}
