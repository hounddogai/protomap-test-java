package com.acme.finance.closeops.periodclose.mapping;

/** How screens and exports show a period close mapping. */
public record PeriodCloseMappingView(
        String code,
        String name,
        String budget,
        String margin,
        String score,
        String bookingDateText,
        String priority,
        String weight,
        String approvalLimit,
        String statusLabel) {}
