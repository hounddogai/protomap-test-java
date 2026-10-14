package com.acme.finance.spendctl.spendlimit.limitrule;

/** How screens and exports show a rolling spend limit review. */
public record RollingSpendLimitReviewView(
        String code,
        String labelText,
        String priority,
        String batchSize,
        String sequence,
        String updatedAtText,
        String durationMinutes,
        String scoreText,
        String startsAt,
        String pinned,
        String fiscalPeriod,
        String statusLabel) {}
