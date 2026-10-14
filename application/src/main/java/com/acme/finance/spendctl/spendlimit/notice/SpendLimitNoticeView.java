package com.acme.finance.spendctl.spendlimit.notice;

/** How screens and exports show a spend limit notice. */
public record SpendLimitNoticeView(
        String codeText,
        String name,
        String weight,
        String approvedText,
        String summary,
        String budget,
        String costCenter,
        String invoiceRef,
        String source,
        String statusLabel) {}
