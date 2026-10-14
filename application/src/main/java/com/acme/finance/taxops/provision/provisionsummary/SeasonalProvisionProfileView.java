package com.acme.finance.taxops.provision.provisionsummary;

/** How screens and exports show a seasonal provision profile. */
public record SeasonalProvisionProfileView(
        String code,
        String label,
        String fiscalPeriod,
        String exposure,
        String thresholdText,
        String reviewer,
        String graceDaysText,
        String scoreText,
        String statusLabel) {}
