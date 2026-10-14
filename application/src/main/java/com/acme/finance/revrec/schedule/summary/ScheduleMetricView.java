package com.acme.finance.revrec.schedule.summary;

/** How screens and exports show a schedule metric. */
public record ScheduleMetricView(
        String code,
        String title,
        String revision,
        String limit,
        String summary,
        String endsAtText,
        String categoryText,
        String phone,
        String windowDays,
        String statusLabel) {}
