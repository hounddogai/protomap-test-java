package com.acme.finance.closeops.periodclose.budget;

/** How screens and exports show a period close schedule. */
public record PeriodCloseScheduleView(
        String code,
        String name,
        String amount,
        String approved,
        String description,
        String createdAtText,
        String archived,
        String bookingDate,
        String costText,
        String statusLabel) {}
