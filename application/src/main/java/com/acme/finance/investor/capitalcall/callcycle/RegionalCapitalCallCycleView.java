package com.acme.finance.investor.capitalcall.callcycle;

/** How screens and exports show a regional capital call cycle. */
public record RegionalCapitalCallCycleView(
        String codeText,
        String nameText,
        String approvedText,
        String createdAt,
        String reviewer,
        String statusLabel) {}
