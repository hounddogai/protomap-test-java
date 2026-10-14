package com.acme.finance.spendctl.approvalchain.chainquota;

/** How screens and exports show a capped approval chain summary. */
public record CappedApprovalChainSummaryView(
        String code,
        String title,
        String durationMinutesText,
        String archived,
        String sequence,
        String statusLabel) {}
