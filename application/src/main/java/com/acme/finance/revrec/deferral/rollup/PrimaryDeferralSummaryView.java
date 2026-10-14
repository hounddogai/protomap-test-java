package com.acme.finance.revrec.deferral.rollup;

/** How screens and exports show a primary deferral summary. */
public record PrimaryDeferralSummaryView(
        String code,
        String label,
        String score,
        String rate,
        String ceiling,
        String tenorDays,
        String archived,
        String fiscalPeriod,
        String margin,
        String valueDate,
        String statusLabel) {}
