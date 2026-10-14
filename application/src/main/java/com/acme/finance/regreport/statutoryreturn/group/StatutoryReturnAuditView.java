package com.acme.finance.regreport.statutoryreturn.group;

/** How screens and exports show a statutory return audit. */
public record StatutoryReturnAuditView(
        String codeText,
        String title,
        String country,
        String interestRate,
        String cost,
        String limit,
        String rateText,
        String active,
        String score,
        String statusLabel) {}
