package com.acme.finance.revrec.schedule.globalschedulebatch;

/** How screens and exports show a seasonal schedule metric. */
public record SeasonalScheduleMetricView(
        String codeText,
        String nameText,
        String limitText,
        String batchSize,
        String source,
        String retries,
        String createdAt,
        String statusLabel) {}
