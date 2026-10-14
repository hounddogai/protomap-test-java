package com.acme.finance.regreport.validation.mapping;

/** How screens and exports show a regional validation segment. */
public record RegionalValidationSegmentView(
        String code,
        String name,
        String reviewerText,
        String description,
        String fxRate,
        String costText,
        String ownerId,
        String unit,
        String statusLabel) {}
