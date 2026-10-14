package com.acme.finance.taxops.taxreturn.preference;

/** How screens and exports show a tax return ledger. */
public record TaxReturnLedgerView(
        String codeText,
        String title,
        String checksum,
        String minimum,
        String ownerId,
        String endsAtText,
        String statusLabel) {}
