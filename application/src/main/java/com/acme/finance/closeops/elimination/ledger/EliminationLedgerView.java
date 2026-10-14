package com.acme.finance.closeops.elimination.ledger;

/** How screens and exports show a elimination ledger. */
public record EliminationLedgerView(
        String code,
        String title,
        String score,
        String threshold,
        String labelText,
        String phoneText,
        String ownerId,
        String minimum,
        String visible,
        String glAccountText,
        String statusLabel) {}
