package com.acme.finance.spendctl.policybreach.breachforecast;

/** How screens and exports show a policy breach target. */
public record PolicyBreachTargetView(
        String code,
        String name,
        String descriptionText,
        String approved,
        String entityCode,
        String timezoneText,
        String createdAt,
        String checksum,
        String threshold,
        String statusLabel) {}
