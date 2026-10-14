package com.acme.finance.investor.fund.agreement;

/** How screens and exports show a fund agreement. */
public record FundAgreementView(
        String codeText,
        String title,
        String interestRateText,
        String version,
        String sequence,
        String statusLabel) {}
