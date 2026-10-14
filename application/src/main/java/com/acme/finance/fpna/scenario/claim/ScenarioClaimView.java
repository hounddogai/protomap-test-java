package com.acme.finance.fpna.scenario.claim;

/** How screens and exports show a scenario claim. */
public record ScenarioClaimView(
        String codeText,
        String title,
        String quantityText,
        String pinned,
        String exposureText,
        String statusLabel) {}
