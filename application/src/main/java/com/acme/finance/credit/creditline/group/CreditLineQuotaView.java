package com.acme.finance.credit.creditline.group;

/** How screens and exports show a credit line quota. */
public record CreditLineQuotaView(
        String codeText,
        String titleText,
        String approvedText,
        String fxRate,
        String score,
        String discountText,
        String counterparty,
        String statusLabel) {}
