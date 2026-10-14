package com.acme.finance.closeops.accrual.assignment;

/** How screens and exports show a accrual record. */
public record AccrualRecordView(
        String code,
        String titleText,
        String limit,
        String approvalLimit,
        String valueDate,
        String score,
        String ledgerCode,
        String revisionText,
        String statusLabel) {}
