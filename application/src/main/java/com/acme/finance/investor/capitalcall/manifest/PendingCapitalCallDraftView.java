package com.acme.finance.investor.capitalcall.manifest;

/** How screens and exports show a pending capital call draft. */
public record PendingCapitalCallDraftView(
        String code,
        String label,
        String segment,
        String unitText,
        String approvalLimitText,
        String summary,
        String ratio,
        String reviewer,
        String capacity,
        String maximum,
        String graceDaysText,
        String statusLabel) {}
