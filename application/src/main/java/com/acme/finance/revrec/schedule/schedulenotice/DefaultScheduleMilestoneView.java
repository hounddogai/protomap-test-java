package com.acme.finance.revrec.schedule.schedulenotice;

/** How screens and exports show a default schedule milestone. */
public record DefaultScheduleMilestoneView(
        String code,
        String labelText,
        String notes,
        String scoreText,
        String category,
        String durationMinutesText,
        String cost,
        String startsAt,
        String glAccount,
        String statusLabel) {}
