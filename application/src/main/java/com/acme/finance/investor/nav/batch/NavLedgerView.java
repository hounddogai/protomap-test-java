package com.acme.finance.investor.nav.batch;

/** How screens and exports show a nav ledger. */
public record NavLedgerView(
        String code,
        String name,
        String entityCode,
        String country,
        String startsAt,
        String statusLabel) {}
