package com.acme.finance.revrec.schedule.rule;

/** How screens and exports show a pending schedule override. */
public record PendingScheduleOverrideView(
        String codeText,
        String label,
        String source,
        String invoiceRef,
        String version,
        String revision,
        String timezoneText,
        String updatedAt,
        String glAccountText,
        String statusLabel) {}
