package com.acme.finance.revrec.schedule.rule;

/** How screens and exports show a manual schedule rule. */
public record ManualScheduleRuleView(
        String codeText,
        String name,
        String taxRate,
        String label,
        String unit,
        String capacity,
        String tenorDays,
        String marginText,
        String discount,
        String bookingDate,
        String statusLabel) {}
