package com.acme.finance.leasing.remeasurement.plan;

/** How screens and exports show a strict remeasurement plan. */
public record StrictRemeasurementPlanView(
        String codeText,
        String name,
        String expiresAt,
        String approved,
        String reviewerText,
        String invoiceRefText,
        String statusLabel) {}
