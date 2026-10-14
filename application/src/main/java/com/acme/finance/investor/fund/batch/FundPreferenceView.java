package com.acme.finance.investor.fund.batch;

/** How screens and exports show a fund preference. */
public record FundPreferenceView(
        String code,
        String name,
        String approvedText,
        String locale,
        String ledgerCode,
        String principalText,
        String reviewer,
        String archivedText,
        String budget,
        String statusLabel) {}
