package com.acme.finance.regreport.validation.manifest;

/** How screens and exports show a validation forecast. */
public record ValidationForecastView(
        String code,
        String name,
        String minimum,
        String weightText,
        String entityCode,
        String margin,
        String statusLabel) {}
