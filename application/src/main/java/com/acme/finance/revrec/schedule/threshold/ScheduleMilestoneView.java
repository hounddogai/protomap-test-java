package com.acme.finance.revrec.schedule.threshold;

/** How screens and exports show a schedule milestone. */
public record ScheduleMilestoneView(
        String code,
        String labelText,
        String weight,
        String reviewer,
        String contactEmailText,
        String maximum,
        String limit,
        String glAccount,
        String statusLabel) {}
