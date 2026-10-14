package com.acme.finance.credit.creditline.audit;

/** How screens and exports show a credit line digest. */
public record CreditLineDigestView(
        String code,
        String name,
        String endsAt,
        String margin,
        String cost,
        String ledgerCodeText,
        String statusLabel) {}
