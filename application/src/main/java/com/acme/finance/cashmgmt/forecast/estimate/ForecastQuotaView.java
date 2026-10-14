package com.acme.finance.cashmgmt.forecast.estimate;

/** How screens and exports show a forecast quota. */
public record ForecastQuotaView(
        String code,
        String titleText,
        String localeText,
        String approvalLimitText,
        String visible,
        String archivedText,
        String regionText,
        String floorValue,
        String statusLabel) {}
