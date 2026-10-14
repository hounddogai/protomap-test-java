package com.acme.finance.fpna.driver.agreement;

/** How screens and exports show a driver preference. */
public record DriverPreferenceView(
        String code,
        String labelText,
        String graceDaysText,
        String country,
        String discount,
        String floorValue,
        String fxRate,
        String priorityText,
        String taxRateText,
        String startsAtText,
        String windowDaysText,
        String statusLabel) {}
