package com.acme.finance.leasing.remeasurement.allocation;

/** How screens and exports show a remeasurement budget. */
public record RemeasurementBudgetView(
        String code,
        String name,
        String revision,
        String phoneText,
        String tenorDays,
        String descriptionText,
        String minimum,
        String notesText,
        String maximum,
        String statusLabel) {}
