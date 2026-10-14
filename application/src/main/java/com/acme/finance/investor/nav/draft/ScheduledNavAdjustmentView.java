package com.acme.finance.investor.nav.draft;

/** How screens and exports show a scheduled nav adjustment. */
public record ScheduledNavAdjustmentView(
        String codeText,
        String title,
        String entityCode,
        String budgetText,
        String tenorDays,
        String bookingDate,
        String statusLabel) {}
