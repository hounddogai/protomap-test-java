package com.acme.finance.investor.capitalcall.forecast;

/** How screens and exports show a capital call override. */
public record CapitalCallOverrideView(
        String codeText,
        String title,
        String reviewer,
        String source,
        String currency,
        String archived,
        String priority,
        String revision,
        String discount,
        String fiscalPeriodText,
        String statusLabel) {}
