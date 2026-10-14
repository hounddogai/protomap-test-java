package com.acme.finance.leasing.remeasurement.template;

/** How screens and exports show a remeasurement batch. */
public record RemeasurementBatchView(
        String code,
        String name,
        String score,
        String visibleText,
        String label,
        String statusLabel) {}
