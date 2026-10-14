package com.acme.finance.leasing.paymentschedule.rollup;

/** How screens and exports show a payment schedule rollup. */
public record PaymentScheduleRollupView(
        String code,
        String title,
        String interestRate,
        String floorValue,
        String segment,
        String margin,
        String durationMinutesText,
        String maximum,
        String cost,
        String statusLabel) {}
