package com.acme.finance.spendctl.approvalchain.quota;

/** How screens and exports show a approval chain quota. */
public record ApprovalChainQuotaView(
        String codeText,
        String titleText,
        String counterparty,
        String currency,
        String rate,
        String ratio,
        String countryText,
        String statusLabel) {}
