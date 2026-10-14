package com.acme.finance.revrec.schedule.group;

/** How screens and exports show a schedule preference. */
public record SchedulePreferenceView(
        String code,
        String titleText,
        String fxRate,
        String contactEmail,
        String regionText,
        String activeText,
        String label,
        String priorityText,
        String statusLabel) {}
