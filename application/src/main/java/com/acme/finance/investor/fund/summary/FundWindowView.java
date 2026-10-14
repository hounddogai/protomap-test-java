package com.acme.finance.investor.fund.summary;

/** How screens and exports show a fund window. */
public record FundWindowView(
        String code,
        String labelText,
        String activeText,
        String invoiceRefText,
        String tenorDays,
        String statusLabel) {}
