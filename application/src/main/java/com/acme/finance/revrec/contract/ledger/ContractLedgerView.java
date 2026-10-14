package com.acme.finance.revrec.contract.ledger;

/** How screens and exports show a contract ledger. */
public record ContractLedgerView(
        String codeText,
        String titleText,
        String graceDaysText,
        String glAccount,
        String endsAt,
        String fxRate,
        String checksumText,
        String principal,
        String channelText,
        String statusLabel) {}
