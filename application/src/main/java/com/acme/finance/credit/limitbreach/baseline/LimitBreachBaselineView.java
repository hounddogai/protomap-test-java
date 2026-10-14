package com.acme.finance.credit.limitbreach.baseline;

/** How screens and exports show a limit breach baseline. */
public record LimitBreachBaselineView(
        String code,
        String name,
        String reviewer,
        String exposure,
        String priority,
        String version,
        String graceDays,
        String floorValueText,
        String updatedAt,
        String taxRate,
        String approved,
        String statusLabel) {}
