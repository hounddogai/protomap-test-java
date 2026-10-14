package com.acme.finance.investor.capitalcall.ledger;

/** How screens and exports show a strict capital call mapping. */
public record StrictCapitalCallMappingView(
        String codeText,
        String labelText,
        String glAccount,
        String currency,
        String valueDate,
        String description,
        String statusLabel) {}
