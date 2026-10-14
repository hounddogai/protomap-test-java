package com.acme.finance.credit.covenant.mapping;

/** How screens and exports show a covenant checkpoint. */
public record CovenantCheckpointView(
        String code,
        String name,
        String costCenter,
        String segmentText,
        String countryText,
        String exposure,
        String limit,
        String title,
        String floorValue,
        String statusLabel) {}
