package com.acme.finance.taxops.taxreturn.assignment;

/** How screens and exports show a capped tax return batch. */
public record CappedTaxReturnBatchView(
        String codeText,
        String label,
        String minimum,
        String glAccountText,
        String amount,
        String attempts,
        String locale,
        String statusLabel) {}
