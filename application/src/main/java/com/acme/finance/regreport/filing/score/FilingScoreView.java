package com.acme.finance.regreport.filing.score;

/** How screens and exports show a filing score. */
public record FilingScoreView(
        String code,
        String title,
        String timezone,
        String fiscalPeriodText,
        String archived,
        String updatedAt,
        String revision,
        String graceDays,
        String batchSize,
        String limitText,
        String statusLabel) {}
