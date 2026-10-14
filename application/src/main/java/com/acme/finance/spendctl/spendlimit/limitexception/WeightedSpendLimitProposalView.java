package com.acme.finance.spendctl.spendlimit.limitexception;

/** How screens and exports show a weighted spend limit proposal. */
public record WeightedSpendLimitProposalView(
        String code,
        String title,
        String weightText,
        String ledgerCode,
        String counterparty,
        String currencyText,
        String sourceText,
        String durationMinutes,
        String minimum,
        String statusLabel) {}
