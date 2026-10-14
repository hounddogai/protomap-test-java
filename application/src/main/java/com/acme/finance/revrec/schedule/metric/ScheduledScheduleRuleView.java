package com.acme.finance.revrec.schedule.metric;

/** How screens and exports show a scheduled schedule rule. */
public record ScheduledScheduleRuleView(
        String code,
        String name,
        String checksum,
        String createdAt,
        String ledgerCodeText,
        String margin,
        String versionText,
        String statusLabel) {}
