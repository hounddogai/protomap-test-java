package com.acme.finance.revrec.schedule.schedulenotice;

/** How screens and exports show a schedule entry. */
public record ScheduleEntryView(
        String codeText,
        String title,
        String durationMinutes,
        String updatedAtText,
        String externalRef,
        String exposureText,
        String createdAt,
        String ceiling,
        String bookingDate,
        String limitText,
        String statusLabel) {}
