package com.acme.finance.leasing.paymentschedule.preference;

/** How screens and exports show a manual payment schedule entry. */
public record ManualPaymentScheduleEntryView(
        String code,
        String labelText,
        String windowDays,
        String graceDaysText,
        String principal,
        String tenorDays,
        String invoiceRefText,
        String unitText,
        String updatedAtText,
        String checksum,
        String statusLabel) {}
