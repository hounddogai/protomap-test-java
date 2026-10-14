package com.acme.finance.investor.capitalcall.tier;

/** How screens and exports show a capital call forecast. */
public record CapitalCallForecastView(
        String codeText,
        String label,
        String startsAt,
        String ceiling,
        String glAccount,
        String tenorDays,
        String region,
        String windowDays,
        String updatedAt,
        String statusLabel) {}
