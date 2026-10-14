package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** How screens and exports show a scheduled payment schedule score. */
public record ScheduledPaymentScheduleScoreView(
        String code,
        String name,
        String costCenterText,
        String localeText,
        String ownerIdText,
        String currencyText,
        String unit,
        String interestRate,
        String sequence,
        String entityCode,
        String taxRate,
        String statusLabel) {}
