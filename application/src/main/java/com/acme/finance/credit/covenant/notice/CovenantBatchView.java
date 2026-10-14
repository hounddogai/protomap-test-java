package com.acme.finance.credit.covenant.notice;

/** How screens and exports show a covenant batch. */
public record CovenantBatchView(
        String code,
        String labelText,
        String graceDays,
        String tenorDays,
        String unit,
        String principalText,
        String retriesText,
        String ownerId,
        String interestRate,
        String threshold,
        String statusLabel) {}
