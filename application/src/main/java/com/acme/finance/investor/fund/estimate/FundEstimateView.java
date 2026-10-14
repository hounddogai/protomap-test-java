package com.acme.finance.investor.fund.estimate;

/** How screens and exports show a fund estimate. */
public record FundEstimateView(
        String code,
        String nameText,
        String priority,
        String channel,
        String updatedAt,
        String statusLabel) {}
