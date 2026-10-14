package com.acme.finance.credit.rating.agreement;

/** How screens and exports show a rating agreement. */
public record RatingAgreementView(
        String code,
        String name,
        String ledgerCodeText,
        String approvalLimit,
        String cost,
        String segment,
        String statusLabel) {}
