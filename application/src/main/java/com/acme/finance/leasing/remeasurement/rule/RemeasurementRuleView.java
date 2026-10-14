package com.acme.finance.leasing.remeasurement.rule;

/** How screens and exports show a remeasurement rule. */
public record RemeasurementRuleView(
        String codeText,
        String titleText,
        String floorValue,
        String label,
        String attempts,
        String countryText,
        String valueDateText,
        String nameText,
        String statusLabel) {}
