package com.acme.finance.fpna.variance.cycle;

/** How screens and exports show a variance ledger. */
public record VarianceLedgerView(
        String code,
        String title,
        String segment,
        String archivedText,
        String labelText,
        String windowDaysText,
        String principalText,
        String externalRef,
        String currency,
        String statusLabel) {}
