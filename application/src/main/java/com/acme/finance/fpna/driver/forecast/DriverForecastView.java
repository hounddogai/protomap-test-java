package com.acme.finance.fpna.driver.forecast;

/** How screens and exports show a driver forecast. */
public record DriverForecastView(
        String code,
        String titleText,
        String capacity,
        String exposure,
        String entityCode,
        String principal,
        String description,
        String statusLabel) {}
