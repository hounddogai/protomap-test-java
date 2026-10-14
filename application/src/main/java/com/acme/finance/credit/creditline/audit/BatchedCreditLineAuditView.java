package com.acme.finance.credit.creditline.audit;

/** How screens and exports show a batched credit line audit. */
public record BatchedCreditLineAuditView(
        String code,
        String labelText,
        String discountText,
        String cost,
        String phone,
        String externalRefText,
        String retries,
        String statusLabel) {}
