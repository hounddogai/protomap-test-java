package com.acme.finance.revrec.schedule.allocation;

/** How screens and exports show a schedule target. */
public record ScheduleTargetView(
        String code,
        String nameText,
        String createdAt,
        String visible,
        String interestRate,
        String ratio,
        String sequence,
        String threshold,
        String bookingDateText,
        String statusLabel) {}
