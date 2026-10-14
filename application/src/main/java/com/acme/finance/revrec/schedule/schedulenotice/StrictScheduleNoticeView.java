package com.acme.finance.revrec.schedule.schedulenotice;

/** How screens and exports show a strict schedule notice. */
public record StrictScheduleNoticeView(
        String code,
        String title,
        String source,
        String unit,
        String reviewer,
        String approved,
        String archived,
        String active,
        String quantity,
        String statusLabel) {}
