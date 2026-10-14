package com.acme.finance.investor.fund.assignment;

/** How screens and exports show a fund template. */
public record FundTemplateView(
        String code,
        String name,
        String country,
        String ceiling,
        String visibleText,
        String statusLabel) {}
