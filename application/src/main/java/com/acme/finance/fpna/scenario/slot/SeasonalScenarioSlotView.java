package com.acme.finance.fpna.scenario.slot;

/** How screens and exports show a seasonal scenario slot. */
public record SeasonalScenarioSlotView(
        String codeText,
        String title,
        String description,
        String exposure,
        String externalRef,
        String amount,
        String label,
        String minimum,
        String entityCodeText,
        String windowDaysText,
        String statusLabel) {}
