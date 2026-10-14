package com.acme.finance.leasing.remeasurement.mapping;

/** How screens and exports show a rolling remeasurement mapping. */
public record RollingRemeasurementMappingView(
        String code,
        String name,
        String score,
        String createdAt,
        String taxRate,
        String checksum,
        String sequence,
        String statusLabel) {}
