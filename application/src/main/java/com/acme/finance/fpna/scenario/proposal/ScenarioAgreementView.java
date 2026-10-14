package com.acme.finance.fpna.scenario.proposal;

/** How screens and exports show a scenario agreement. */
public record ScenarioAgreementView(
        String codeText,
        String label,
        String segment,
        String description,
        String ownerId,
        String exposureText,
        String counterparty,
        String minimum,
        String discount,
        String statusLabel) {}
