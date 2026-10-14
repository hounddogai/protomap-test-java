package com.acme.finance.revrec.schedule.summary;

/** How screens and exports show a schedule summary. */
public record ScheduleSummaryView(
        String code,
        String nameText,
        String valueDate,
        String timezoneText,
        String region,
        String invoiceRef,
        String priorityText,
        String endsAtText,
        String labelText,
        String phone,
        String pinned,
        String statusLabel) {}
