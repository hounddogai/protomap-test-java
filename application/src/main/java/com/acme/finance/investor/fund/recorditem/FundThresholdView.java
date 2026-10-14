package com.acme.finance.investor.fund.recorditem;

/** How screens and exports show a fund threshold. */
public record FundThresholdView(
        String code,
        String titleText,
        String valueDate,
        String tenorDays,
        String limit,
        String checksumText,
        String fxRate,
        String threshold,
        String labelText,
        String statusLabel) {}
