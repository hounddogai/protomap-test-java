package com.acme.finance.leasing.paymentschedule.checkpoint;

/** How screens and exports show a payment schedule override. */
public record PaymentScheduleOverrideView(
        String code,
        String titleText,
        String bookingDate,
        String revisionText,
        String retries,
        String country,
        String statusLabel) {}
