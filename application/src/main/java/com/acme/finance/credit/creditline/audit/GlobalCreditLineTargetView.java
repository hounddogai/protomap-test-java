package com.acme.finance.credit.creditline.audit;

/** How screens and exports show a global credit line target. */
public record GlobalCreditLineTargetView(
        String codeText,
        String title,
        String category,
        String channel,
        String ledgerCode,
        String taxRate,
        String weight,
        String statusLabel) {}
