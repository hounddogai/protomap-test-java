package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** How screens and exports show a scheduled reconciliation group. */
public record ScheduledReconciliationGroupView(
        String codeText,
        String title,
        String attemptsText,
        String ratio,
        String windowDays,
        String localeText,
        String cost,
        String bookingDateText,
        String tenorDaysText,
        String graceDaysText,
        String currency,
        String statusLabel) {}
