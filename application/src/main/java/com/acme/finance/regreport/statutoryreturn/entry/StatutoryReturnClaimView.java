package com.acme.finance.regreport.statutoryreturn.entry;

/** How screens and exports show a statutory return claim. */
public record StatutoryReturnClaimView(
        String code,
        String label,
        String interestRateText,
        String source,
        String attemptsText,
        String taxRate,
        String active,
        String glAccount,
        String priority,
        String amount,
        String statusLabel) {}
