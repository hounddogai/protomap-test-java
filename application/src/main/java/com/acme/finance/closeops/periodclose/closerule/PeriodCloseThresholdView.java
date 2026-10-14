package com.acme.finance.closeops.periodclose.closerule;

/** How screens and exports show a period close threshold. */
public record PeriodCloseThresholdView(
        String code,
        String title,
        String entityCodeText,
        String currency,
        String expiresAt,
        String endsAtText,
        String fxRate,
        String windowDays,
        String glAccount,
        String statusLabel) {}
