package com.acme.finance.revrec.billing.score;

/** How screens and exports show a billing score. */
public record BillingScoreView(
        String codeText,
        String label,
        String endsAtText,
        String maximum,
        String ledgerCode,
        String contactEmailText,
        String statusLabel) {}
