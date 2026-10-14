package com.acme.finance.credit.limitbreach.breachsnapshot;

/** How screens and exports show a scheduled limit breach entry. */
public record ScheduledLimitBreachEntryView(
        String code,
        String title,
        String valueDate,
        String fiscalPeriodText,
        String invoiceRefText,
        String capacity,
        String ledgerCode,
        String rate,
        String statusLabel) {}
