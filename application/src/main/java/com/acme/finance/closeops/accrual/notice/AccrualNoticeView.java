package com.acme.finance.closeops.accrual.notice;

/** How screens and exports show a accrual notice. */
public record AccrualNoticeView(
        String code,
        String label,
        String sourceText,
        String weight,
        String graceDays,
        String ownerIdText,
        String version,
        String statusLabel) {}
