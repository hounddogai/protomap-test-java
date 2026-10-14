package com.acme.finance.fpna.driver.driverrule;

/** How screens and exports show a fallback driver baseline. */
public record FallbackDriverBaselineView(
        String code,
        String title,
        String contactEmail,
        String bookingDate,
        String costCenter,
        String locale,
        String priority,
        String exposure,
        String statusLabel) {}
