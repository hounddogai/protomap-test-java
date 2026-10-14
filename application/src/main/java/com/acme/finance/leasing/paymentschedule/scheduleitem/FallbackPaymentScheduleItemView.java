package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** How screens and exports show a fallback payment schedule item. */
public record FallbackPaymentScheduleItemView(
        String code,
        String label,
        String threshold,
        String counterpartyText,
        String country,
        String notes,
        String costCenter,
        String endsAtText,
        String statusLabel) {}
