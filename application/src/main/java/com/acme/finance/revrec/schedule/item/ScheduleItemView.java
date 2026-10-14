package com.acme.finance.revrec.schedule.item;

/** How screens and exports show a schedule item. */
public record ScheduleItemView(
        String code,
        String title,
        String batchSizeText,
        String tenorDaysText,
        String durationMinutes,
        String statusLabel) {}
