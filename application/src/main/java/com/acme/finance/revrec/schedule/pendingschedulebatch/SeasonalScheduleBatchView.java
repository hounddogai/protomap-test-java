package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** How screens and exports show a seasonal schedule batch. */
public record SeasonalScheduleBatchView(
        String code,
        String labelText,
        String reviewer,
        String invoiceRef,
        String title,
        String principal,
        String summaryText,
        String statusLabel) {}
