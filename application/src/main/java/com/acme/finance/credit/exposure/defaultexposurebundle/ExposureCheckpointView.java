package com.acme.finance.credit.exposure.defaultexposurebundle;

/** How screens and exports show a exposure checkpoint. */
public record ExposureCheckpointView(
        String code,
        String titleText,
        String regionText,
        String valueDate,
        String country,
        String createdAt,
        String bookingDate,
        String quantityText,
        String activeText,
        String statusLabel) {}
