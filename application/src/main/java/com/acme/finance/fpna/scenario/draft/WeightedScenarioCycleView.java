package com.acme.finance.fpna.scenario.draft;

/** How screens and exports show a weighted scenario cycle. */
public record WeightedScenarioCycleView(
        String codeText,
        String label,
        String approved,
        String tenorDays,
        String sourceText,
        String statusLabel) {}
