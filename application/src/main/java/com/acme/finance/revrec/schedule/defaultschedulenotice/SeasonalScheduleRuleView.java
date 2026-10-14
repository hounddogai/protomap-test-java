package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** How screens and exports show a seasonal schedule rule. */
public record SeasonalScheduleRuleView(
        String code,
        String nameText,
        String bookingDate,
        String exposure,
        String pinned,
        String statusLabel) {}
