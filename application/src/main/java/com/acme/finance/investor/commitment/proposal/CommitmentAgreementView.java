package com.acme.finance.investor.commitment.proposal;

/** How screens and exports show a commitment agreement. */
public record CommitmentAgreementView(
        String code,
        String labelText,
        String contactEmailText,
        String glAccountText,
        String timezoneText,
        String costText,
        String categoryText,
        String valueDate,
        String statusLabel) {}
