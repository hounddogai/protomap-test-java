package com.acme.finance.leasing.paymentschedule.proposal;

/** How screens and exports show a primary payment schedule rollup. */
public record PrimaryPaymentScheduleRollupView(
        String code,
        String name,
        String taxRate,
        String contactEmail,
        String ratio,
        String quantityText,
        String approvalLimit,
        String source,
        String statusLabel) {}
