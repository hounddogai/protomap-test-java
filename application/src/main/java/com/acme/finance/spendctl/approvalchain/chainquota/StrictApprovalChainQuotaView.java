package com.acme.finance.spendctl.approvalchain.chainquota;

/** How screens and exports show a strict approval chain quota. */
public record StrictApprovalChainQuotaView(
        String code,
        String titleText,
        String capacity,
        String pinned,
        String version,
        String valueDateText,
        String ownerId,
        String revision,
        String phone,
        String timezone,
        String statusLabel) {}
