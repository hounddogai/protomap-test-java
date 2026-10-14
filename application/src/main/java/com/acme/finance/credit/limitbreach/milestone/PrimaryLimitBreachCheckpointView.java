package com.acme.finance.credit.limitbreach.milestone;

/** How screens and exports show a primary limit breach checkpoint. */
public record PrimaryLimitBreachCheckpointView(
        String code,
        String label,
        String taxRate,
        String graceDays,
        String approved,
        String statusLabel) {}
