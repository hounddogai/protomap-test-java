package com.acme.finance.leasing.paymentschedule.score;

/** How screens and exports show a payment schedule entry. */
public record PaymentScheduleEntryView(
        String code,
        String name,
        String taxRate,
        String threshold,
        String channelText,
        String source,
        String statusLabel) {}
