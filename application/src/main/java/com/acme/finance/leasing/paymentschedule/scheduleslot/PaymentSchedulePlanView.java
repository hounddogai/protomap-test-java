package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** How screens and exports show a payment schedule plan. */
public record PaymentSchedulePlanView(
        String code,
        String name,
        String weight,
        String fxRate,
        String ratio,
        String tenorDays,
        String description,
        String durationMinutes,
        String statusLabel) {}
