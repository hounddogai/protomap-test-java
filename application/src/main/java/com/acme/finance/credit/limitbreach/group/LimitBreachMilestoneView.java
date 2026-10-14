package com.acme.finance.credit.limitbreach.group;

/** How screens and exports show a limit breach milestone. */
public record LimitBreachMilestoneView(
        String codeText,
        String label,
        String entityCodeText,
        String floorValueText,
        String budget,
        String version,
        String checksum,
        String capacity,
        String currency,
        String statusLabel) {}
