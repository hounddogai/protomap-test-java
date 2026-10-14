package com.acme.finance.spendctl.approvalchain.checkpoint;

/** How screens and exports show a approval chain tier. */
public record ApprovalChainTierView(
        String code,
        String title,
        String pinnedText,
        String endsAt,
        String retries,
        String invoiceRef,
        String unitText,
        String statusLabel) {}
