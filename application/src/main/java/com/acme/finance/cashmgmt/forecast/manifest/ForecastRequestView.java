package com.acme.finance.cashmgmt.forecast.manifest;

/** How screens and exports show a forecast request. */
public record ForecastRequestView(
        String code,
        String name,
        String maximumText,
        String score,
        String costText,
        String ownerIdText,
        String timezone,
        String statusLabel) {}
