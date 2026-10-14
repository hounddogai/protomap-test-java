package com.acme.finance.revrec.schedule.claim;

/** How screens and exports show a scheduled schedule assignment. */
public record ScheduledScheduleAssignmentView(
        String codeText,
        String name,
        String glAccount,
        String capacity,
        String source,
        String statusLabel) {}
