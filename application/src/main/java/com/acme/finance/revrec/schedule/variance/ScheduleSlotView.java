package com.acme.finance.revrec.schedule.variance;

/** How screens and exports show a schedule slot. */
public record ScheduleSlotView(
        String code,
        String name,
        String valueDate,
        String sourceText,
        String updatedAt,
        String externalRef,
        String exposureText,
        String glAccountText,
        String statusLabel) {}
