package com.acme.finance.investor.capitalcall.callestimate;

/** How screens and exports show a capital call ledger. */
public record CapitalCallLedgerView(
        String code,
        String nameText,
        String country,
        String cost,
        String principal,
        String budget,
        String statusLabel) {}
