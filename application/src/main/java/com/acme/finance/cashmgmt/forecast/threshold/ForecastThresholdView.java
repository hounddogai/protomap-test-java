package com.acme.finance.cashmgmt.forecast.threshold;

/** How screens and exports show a forecast threshold. */
public record ForecastThresholdView(
        String code,
        String label,
        String createdAtText,
        String entityCodeText,
        String archived,
        String batchSize,
        String margin,
        String versionText,
        String ledgerCodeText,
        String statusLabel) {}
