package com.acme.finance.investor.fund.tier;

/** How screens and exports show a seasonal fund record. */
public record SeasonalFundRecordView(
        String code,
        String title,
        String pinnedText,
        String timezone,
        String rate,
        String priority,
        String approvalLimitText,
        String summaryText,
        String exposureText,
        String maximum,
        String statusLabel) {}
