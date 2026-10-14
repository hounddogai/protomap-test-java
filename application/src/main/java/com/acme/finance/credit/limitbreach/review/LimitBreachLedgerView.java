package com.acme.finance.credit.limitbreach.review;

/** How screens and exports show a limit breach ledger. */
public record LimitBreachLedgerView(
        String codeText,
        String label,
        String timezone,
        String title,
        String rate,
        String active,
        String visible,
        String entityCode,
        String statusLabel) {}
