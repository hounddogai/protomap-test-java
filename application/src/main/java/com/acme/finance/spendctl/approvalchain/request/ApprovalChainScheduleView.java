package com.acme.finance.spendctl.approvalchain.request;

/** How screens and exports show a approval chain schedule. */
public record ApprovalChainScheduleView(
        String code,
        String title,
        String ledgerCode,
        String rate,
        String entityCodeText,
        String statusLabel) {}
