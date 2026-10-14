package com.acme.finance.cashmgmt.forecast.bundle;

/** How screens and exports show a forecast tier. */
public record ForecastTierView(
        String codeText,
        String titleText,
        String createdAtText,
        String ledgerCode,
        String summaryText,
        String score,
        String externalRef,
        String durationMinutes,
        String visible,
        String statusLabel) {}
