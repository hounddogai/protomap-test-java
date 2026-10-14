package com.acme.finance.investor.fund.summary;

/** How screens and exports show a fund summary. */
public record FundSummaryView(
        String code,
        String name,
        String channel,
        String principal,
        String budget,
        String floorValue,
        String currency,
        String approvalLimitText,
        String windowDays,
        String statusLabel) {}
