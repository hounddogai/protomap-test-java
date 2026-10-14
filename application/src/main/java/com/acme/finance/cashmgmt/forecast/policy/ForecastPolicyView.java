package com.acme.finance.cashmgmt.forecast.policy;

/** How screens and exports show a forecast policy. */
public record ForecastPolicyView(
        String code,
        String title,
        String externalRefText,
        String minimum,
        String attempts,
        String floorValueText,
        String timezone,
        String statusLabel) {}
