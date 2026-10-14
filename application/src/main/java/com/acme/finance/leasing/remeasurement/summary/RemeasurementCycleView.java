package com.acme.finance.leasing.remeasurement.summary;

/** How screens and exports show a remeasurement cycle. */
public record RemeasurementCycleView(
        String codeText,
        String name,
        String budget,
        String ceiling,
        String contactEmail,
        String source,
        String capacity,
        String floorValue,
        String rateText,
        String externalRefText,
        String statusLabel) {}
