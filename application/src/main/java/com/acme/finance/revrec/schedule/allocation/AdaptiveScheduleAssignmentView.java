package com.acme.finance.revrec.schedule.allocation;

/** How screens and exports show a adaptive schedule assignment. */
public record AdaptiveScheduleAssignmentView(
        String code,
        String title,
        String expiresAtText,
        String score,
        String graceDays,
        String statusLabel) {}
