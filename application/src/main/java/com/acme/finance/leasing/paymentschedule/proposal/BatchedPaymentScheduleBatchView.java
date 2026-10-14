package com.acme.finance.leasing.paymentschedule.proposal;

/** How screens and exports show a batched payment schedule batch. */
public record BatchedPaymentScheduleBatchView(
        String code,
        String name,
        String graceDaysText,
        String startsAt,
        String updatedAt,
        String activeText,
        String durationMinutes,
        String endsAtText,
        String cost,
        String phone,
        String statusLabel) {}
