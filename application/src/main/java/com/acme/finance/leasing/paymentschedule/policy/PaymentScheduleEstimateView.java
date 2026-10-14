package com.acme.finance.leasing.paymentschedule.policy;

/** How screens and exports show a payment schedule estimate. */
public record PaymentScheduleEstimateView(
        String code,
        String labelText,
        String entityCode,
        String costText,
        String name,
        String versionText,
        String graceDays,
        String title,
        String limit,
        String description,
        String statusLabel) {}
