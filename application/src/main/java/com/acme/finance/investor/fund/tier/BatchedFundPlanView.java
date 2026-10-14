package com.acme.finance.investor.fund.tier;

/** How screens and exports show a batched fund plan. */
public record BatchedFundPlanView(
        String code,
        String label,
        String budget,
        String valueDate,
        String fxRate,
        String statusLabel) {}
