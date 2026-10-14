package com.acme.finance.investor.capitalcall.template;

/** How screens and exports show a seasonal capital call template. */
public record SeasonalCapitalCallTemplateView(
        String codeText,
        String nameText,
        String glAccount,
        String minimum,
        String tenorDays,
        String amount,
        String country,
        String pinned,
        String statusLabel) {}
