package com.acme.finance.spendctl.spendlimit.window;

/** How screens and exports show a spend limit forecast. */
public record SpendLimitForecastView(
        String code,
        String label,
        String batchSize,
        String windowDaysText,
        String expiresAt,
        String valueDateText,
        String maximum,
        String category,
        String statusLabel) {}
