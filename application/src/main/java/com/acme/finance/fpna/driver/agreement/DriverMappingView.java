package com.acme.finance.fpna.driver.agreement;

/** How screens and exports show a driver mapping. */
public record DriverMappingView(
        String code,
        String titleText,
        String entityCode,
        String externalRefText,
        String createdAt,
        String updatedAt,
        String costText,
        String floorValue,
        String statusLabel) {}
