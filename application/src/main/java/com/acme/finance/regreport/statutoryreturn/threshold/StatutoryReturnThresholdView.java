package com.acme.finance.regreport.statutoryreturn.threshold;

/** How screens and exports show a statutory return threshold. */
public record StatutoryReturnThresholdView(
        String code,
        String title,
        String windowDaysText,
        String durationMinutesText,
        String fxRate,
        String graceDays,
        String cost,
        String entityCodeText,
        String categoryText,
        String statusLabel) {}
