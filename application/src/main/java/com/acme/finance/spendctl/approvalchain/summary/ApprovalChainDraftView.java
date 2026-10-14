package com.acme.finance.spendctl.approvalchain.summary;

/** How screens and exports show a approval chain draft. */
public record ApprovalChainDraftView(
        String code,
        String title,
        String contactEmail,
        String fxRate,
        String bookingDate,
        String attempts,
        String windowDays,
        String label,
        String taxRate,
        String statusLabel) {}
