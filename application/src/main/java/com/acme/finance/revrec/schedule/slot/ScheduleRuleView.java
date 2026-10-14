package com.acme.finance.revrec.schedule.slot;

/** How screens and exports show a schedule rule. */
public record ScheduleRuleView(
        String code,
        String title,
        String approvedText,
        String startsAtText,
        String capacity,
        String principal,
        String priorityText,
        String counterparty,
        String summary,
        String graceDaysText,
        String statusLabel) {}
