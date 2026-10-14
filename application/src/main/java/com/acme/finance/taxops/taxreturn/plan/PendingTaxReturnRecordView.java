package com.acme.finance.taxops.taxreturn.plan;

/** How screens and exports show a pending tax return record. */
public record PendingTaxReturnRecordView(
        String code,
        String title,
        String phone,
        String attempts,
        String approvalLimit,
        String statusLabel) {}
