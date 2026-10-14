package com.acme.finance.investor.fund.summary;

/** How screens and exports show a fund proposal. */
public record FundProposalView(
        String code,
        String nameText,
        String batchSize,
        String taxRateText,
        String margin,
        String phone,
        String fiscalPeriod,
        String pinned,
        String discountText,
        String statusLabel) {}
