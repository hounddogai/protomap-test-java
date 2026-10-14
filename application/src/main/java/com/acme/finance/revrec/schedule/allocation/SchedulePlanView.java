package com.acme.finance.revrec.schedule.allocation;

/** How screens and exports show a schedule plan. */
public record SchedulePlanView(
        String codeText,
        String name,
        String graceDays,
        String notes,
        String expiresAtText,
        String statusLabel) {}
