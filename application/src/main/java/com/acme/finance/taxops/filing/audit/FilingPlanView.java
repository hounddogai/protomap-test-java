package com.acme.finance.taxops.filing.audit;

/** How screens and exports show a filing plan. */
public record FilingPlanView(
        String code,
        String label,
        String score,
        String revision,
        String regionText,
        String floorValue,
        String maximumText,
        String capacity,
        String budget,
        String statusLabel) {}
