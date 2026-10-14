package com.acme.finance.leasing.remeasurement.allocation;

/** How screens and exports show a remeasurement plan. */
public record RemeasurementPlanView(
        String code,
        String title,
        String margin,
        String visibleText,
        String principal,
        String entityCode,
        String invoiceRefText,
        String statusLabel) {}
