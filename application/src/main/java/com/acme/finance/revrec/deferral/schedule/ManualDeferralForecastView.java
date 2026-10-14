package com.acme.finance.revrec.deferral.schedule;

/** How screens and exports show a manual deferral forecast. */
public record ManualDeferralForecastView(
        String code,
        String labelText,
        String tenorDays,
        String archived,
        String fxRate,
        String startsAtText,
        String reviewer,
        String margin,
        String statusLabel) {}
