package com.acme.finance.leasing.remeasurement.metric;

/** How screens and exports show a remeasurement mapping. */
public record RemeasurementMappingView(
        String code,
        String title,
        String limitText,
        String counterparty,
        String valueDate,
        String label,
        String version,
        String fxRateText,
        String principalText,
        String statusLabel) {}
