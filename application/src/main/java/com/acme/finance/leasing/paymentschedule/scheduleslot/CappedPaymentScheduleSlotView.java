package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** How screens and exports show a capped payment schedule slot. */
public record CappedPaymentScheduleSlotView(
        String code,
        String name,
        String source,
        String interestRateText,
        String revision,
        String statusLabel) {}
