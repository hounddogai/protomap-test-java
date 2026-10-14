package com.acme.finance.investor.fund.estimate;

/** How screens and exports show a fund draft. */
public record FundDraftView(
        String codeText,
        String titleText,
        String ledgerCodeText,
        String region,
        String channelText,
        String score,
        String statusLabel) {}
