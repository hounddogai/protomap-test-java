package com.acme.finance.revrec.schedule.group;

/** How screens and exports show a schedule score. */
public record ScheduleScoreView(
        String code,
        String title,
        String thresholdText,
        String capacity,
        String interestRateText,
        String statusLabel) {}
