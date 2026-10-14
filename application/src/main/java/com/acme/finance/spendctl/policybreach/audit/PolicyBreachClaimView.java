package com.acme.finance.spendctl.policybreach.audit;

/** How screens and exports show a policy breach claim. */
public record PolicyBreachClaimView(
        String codeText,
        String titleText,
        String budget,
        String glAccount,
        String batchSizeText,
        String region,
        String expiresAt,
        String archived,
        String attemptsText,
        String statusLabel) {}
