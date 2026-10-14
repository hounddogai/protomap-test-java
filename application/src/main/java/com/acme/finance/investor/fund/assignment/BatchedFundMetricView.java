package com.acme.finance.investor.fund.assignment;

/** How screens and exports show a batched fund metric. */
public record BatchedFundMetricView(
        String code,
        String nameText,
        String category,
        String interestRate,
        String budget,
        String limitText,
        String glAccount,
        String reviewer,
        String statusLabel) {}
