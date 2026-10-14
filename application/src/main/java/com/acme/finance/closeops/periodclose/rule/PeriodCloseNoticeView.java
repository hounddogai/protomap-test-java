package com.acme.finance.closeops.periodclose.rule;

/** How screens and exports show a period close notice. */
public record PeriodCloseNoticeView(
        String code,
        String name,
        String bookingDate,
        String reviewer,
        String durationMinutesText,
        String label,
        String statusLabel) {}
