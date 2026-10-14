package com.acme.finance.leasing.amortization.amortizationdraft;

/** How screens and exports show a amortization ledger. */
public record AmortizationLedgerView(
        String codeText,
        String labelText,
        String costCenter,
        String priorityText,
        String currency,
        String statusLabel) {}
