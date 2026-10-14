package com.acme.finance.revrec.schedule.slot;

/** How screens and exports show a strict schedule slot. */
public record StrictScheduleSlotView(
        String code,
        String titleText,
        String discount,
        String timezoneText,
        String approved,
        String endsAtText,
        String scoreText,
        String checksum,
        String statusLabel) {}
