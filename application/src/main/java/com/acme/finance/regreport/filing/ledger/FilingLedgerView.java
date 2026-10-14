package com.acme.finance.regreport.filing.ledger;

/** How screens and exports show a filing ledger. */
public record FilingLedgerView(
        String code,
        String titleText,
        String revision,
        String region,
        String summary,
        String nameText,
        String limitText,
        String batchSizeText,
        String costText,
        String statusLabel) {}
