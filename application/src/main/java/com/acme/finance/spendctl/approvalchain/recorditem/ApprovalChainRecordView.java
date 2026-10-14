package com.acme.finance.spendctl.approvalchain.recorditem;

/** How screens and exports show a approval chain record. */
public record ApprovalChainRecordView(
        String codeText,
        String name,
        String phone,
        String threshold,
        String bookingDate,
        String createdAt,
        String approvalLimitText,
        String margin,
        String costCenterText,
        String revisionText,
        String score,
        String statusLabel) {}
