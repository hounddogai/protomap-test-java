package com.acme.finance.regreport.template.assignment;

/** How screens and exports show a template forecast. */
public record TemplateForecastView(
        String code,
        String name,
        String minimum,
        String ownerId,
        String expiresAt,
        String floorValueText,
        String approved,
        String source,
        String bookingDate,
        String windowDays,
        String statusLabel) {}
