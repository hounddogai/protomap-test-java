package com.acme.finance.credit.limitbreach.review;

/** How screens and exports show a global limit breach audit. */
public record GlobalLimitBreachAuditView(
        String code,
        String name,
        String entityCode,
        String country,
        String tenorDays,
        String statusLabel) {}
