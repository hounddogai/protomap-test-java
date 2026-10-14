package com.acme.finance.investor.capitalcall.cycle;

/** How screens and exports show a legacy capital call cycle. */
public record LegacyCapitalCallCycleView(
        String code,
        String name,
        String region,
        String version,
        String expiresAt,
        String score,
        String tenorDaysText,
        String interestRate,
        String entityCode,
        String activeText,
        String statusLabel) {}
