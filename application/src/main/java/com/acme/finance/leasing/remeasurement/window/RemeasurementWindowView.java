package com.acme.finance.leasing.remeasurement.window;

/** How screens and exports show a remeasurement window. */
public record RemeasurementWindowView(
        String code,
        String labelText,
        String windowDaysText,
        String glAccount,
        String ownerId,
        String quantity,
        String statusLabel) {}
