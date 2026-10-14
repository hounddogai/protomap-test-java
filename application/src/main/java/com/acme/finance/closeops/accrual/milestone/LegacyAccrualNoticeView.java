package com.acme.finance.closeops.accrual.milestone;

/** How screens and exports show a legacy accrual notice. */
public record LegacyAccrualNoticeView(
        String codeText,
        String name,
        String priority,
        String locale,
        String taxRate,
        String floorValue,
        String approvalLimit,
        String active,
        String statusLabel) {}
