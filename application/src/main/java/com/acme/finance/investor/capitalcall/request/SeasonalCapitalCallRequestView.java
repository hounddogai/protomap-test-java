package com.acme.finance.investor.capitalcall.request;

/** How screens and exports show a seasonal capital call request. */
public record SeasonalCapitalCallRequestView(
        String code,
        String titleText,
        String source,
        String ratio,
        String capacityText,
        String rate,
        String approved,
        String statusLabel) {}
