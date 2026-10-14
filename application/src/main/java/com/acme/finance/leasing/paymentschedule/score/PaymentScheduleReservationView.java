package com.acme.finance.leasing.paymentschedule.score;

/** How screens and exports show a payment schedule reservation. */
public record PaymentScheduleReservationView(
        String code,
        String title,
        String fiscalPeriod,
        String ceiling,
        String labelText,
        String retries,
        String principal,
        String graceDays,
        String externalRef,
        String rate,
        String statusLabel) {}
