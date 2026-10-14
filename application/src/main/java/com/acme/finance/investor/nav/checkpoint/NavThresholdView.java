package com.acme.finance.investor.nav.checkpoint;

/** How screens and exports show a nav threshold. */
public record NavThresholdView(
        String codeText,
        String title,
        String graceDays,
        String fiscalPeriod,
        String attemptsText,
        String country,
        String quantity,
        String fxRateText,
        String approvalLimitText,
        String statusLabel) {}
