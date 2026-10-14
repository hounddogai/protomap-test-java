package com.acme.finance.credit.limitbreach.bundle;

/** How screens and exports show a limit breach policy. */
public record LimitBreachPolicyView(
        String code,
        String label,
        String scoreText,
        String entityCode,
        String exposure,
        String threshold,
        String phone,
        String statusLabel) {}
