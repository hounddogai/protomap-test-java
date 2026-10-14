package com.acme.finance.leasing.rightofuse.useplan;

/** How screens and exports show a primary right of use quota. */
public record PrimaryRightOfUseQuotaView(
        String codeText,
        String labelText,
        String name,
        String interestRate,
        String summary,
        String entityCode,
        String counterpartyText,
        String fxRate,
        String glAccount,
        String approvedText,
        String statusLabel) {}
