package com.acme.finance.fpna.variance.draft;

/** How screens and exports show a rolling variance draft. */
public record RollingVarianceDraftView(
        String code,
        String name,
        String fiscalPeriod,
        String revision,
        String costText,
        String unit,
        String createdAt,
        String descriptionText,
        String version,
        String statusLabel) {}
