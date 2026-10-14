package com.acme.finance.cashmgmt.cashposition.forecast;

/** How screens and exports show a cash position forecast. */
public record CashPositionForecastView(
        String code,
        String title,
        String archivedText,
        String margin,
        String reviewer,
        String channel,
        String principal,
        String statusLabel) {}
