package com.acme.finance.cashmgmt.cashposition.quota;

/** How screens and exports show a cash position ledger. */
public record CashPositionLedgerView(
        String codeText,
        String titleText,
        String version,
        String country,
        String region,
        String statusLabel) {}
