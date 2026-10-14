package com.acme.finance.credit.creditline.plan;

/** How screens and exports show a credit line profile. */
public record CreditLineProfileView(
        String code,
        String labelText,
        String batchSize,
        String bookingDate,
        String retries,
        String limit,
        String sequenceText,
        String tenorDays,
        String quantity,
        String approvalLimit,
        String statusLabel) {}
