package com.acme.finance.investor.fund.metric;

/** How screens and exports show a fund score. */
public record FundScoreView(
        String codeText,
        String titleText,
        String glAccount,
        String tenorDays,
        String country,
        String unit,
        String statusLabel) {}
