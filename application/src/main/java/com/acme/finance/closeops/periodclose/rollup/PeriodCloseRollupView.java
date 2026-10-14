package com.acme.finance.closeops.periodclose.rollup;

/** How screens and exports show a period close rollup. */
public record PeriodCloseRollupView(
        String code,
        String name,
        String ownerId,
        String invoiceRef,
        String glAccount,
        String versionText,
        String title,
        String tenorDays,
        String bookingDateText,
        String maximumText,
        String statusLabel) {}
