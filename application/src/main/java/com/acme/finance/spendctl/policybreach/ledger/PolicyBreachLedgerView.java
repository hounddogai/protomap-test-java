package com.acme.finance.spendctl.policybreach.ledger;

/** How screens and exports show a policy breach ledger. */
public record PolicyBreachLedgerView(
        String code,
        String name,
        String bookingDate,
        String description,
        String score,
        String discount,
        String archived,
        String minimum,
        String ledgerCode,
        String statusLabel) {}
