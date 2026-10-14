package com.acme.finance.leasing.paymentschedule.score;

/** How screens and exports show a payment schedule score. */
public record PaymentScheduleScoreView(
        String code,
        String title,
        String phoneText,
        String fiscalPeriod,
        String name,
        String archived,
        String category,
        String cost,
        String marginText,
        String country,
        String statusLabel) {}
