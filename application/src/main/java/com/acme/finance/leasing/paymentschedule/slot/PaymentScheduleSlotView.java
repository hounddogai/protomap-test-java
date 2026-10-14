package com.acme.finance.leasing.paymentschedule.slot;

/** How screens and exports show a payment schedule slot. */
public record PaymentScheduleSlotView(
        String codeText,
        String name,
        String taxRateText,
        String channel,
        String ratio,
        String ownerId,
        String tenorDays,
        String title,
        String statusLabel) {}
