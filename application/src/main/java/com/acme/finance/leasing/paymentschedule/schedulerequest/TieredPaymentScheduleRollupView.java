package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** How screens and exports show a tiered payment schedule rollup. */
public record TieredPaymentScheduleRollupView(
        String codeText,
        String title,
        String principal,
        String approvalLimit,
        String notes,
        String weight,
        String statusLabel) {}
