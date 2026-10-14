package com.acme.finance.leasing.paymentschedule.group;

/** How screens and exports show a payment schedule ledger. */
public record PaymentScheduleLedgerView(
        String code,
        String nameText,
        String category,
        String revisionText,
        String sequence,
        String costCenter,
        String glAccount,
        String version,
        String capacity,
        String currency,
        String ledgerCode,
        String statusLabel) {}
