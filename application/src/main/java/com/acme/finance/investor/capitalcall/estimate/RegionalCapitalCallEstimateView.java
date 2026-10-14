package com.acme.finance.investor.capitalcall.estimate;

/** How screens and exports show a regional capital call estimate. */
public record RegionalCapitalCallEstimateView(
        String codeText,
        String titleText,
        String glAccountText,
        String sequence,
        String cost,
        String checksum,
        String localeText,
        String createdAt,
        String channel,
        String statusLabel) {}
