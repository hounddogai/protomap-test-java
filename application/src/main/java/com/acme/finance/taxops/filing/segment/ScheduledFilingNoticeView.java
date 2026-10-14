package com.acme.finance.taxops.filing.segment;

/** How screens and exports show a scheduled filing notice. */
public record ScheduledFilingNoticeView(
        String codeText,
        String labelText,
        String tenorDaysText,
        String unit,
        String notes,
        String maximum,
        String version,
        String rate,
        String statusLabel) {}
