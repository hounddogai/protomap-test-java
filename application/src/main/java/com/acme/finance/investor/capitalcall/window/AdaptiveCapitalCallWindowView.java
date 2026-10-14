package com.acme.finance.investor.capitalcall.window;

/** How screens and exports show a adaptive capital call window. */
public record AdaptiveCapitalCallWindowView(
        String code,
        String title,
        String interestRate,
        String name,
        String contactEmail,
        String amount,
        String startsAt,
        String endsAt,
        String visible,
        String statusLabel) {}
