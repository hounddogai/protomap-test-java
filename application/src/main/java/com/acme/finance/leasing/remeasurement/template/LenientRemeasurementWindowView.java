package com.acme.finance.leasing.remeasurement.template;

/** How screens and exports show a lenient remeasurement window. */
public record LenientRemeasurementWindowView(
        String code,
        String name,
        String revision,
        String titleText,
        String reviewer,
        String channel,
        String localeText,
        String statusLabel) {}
