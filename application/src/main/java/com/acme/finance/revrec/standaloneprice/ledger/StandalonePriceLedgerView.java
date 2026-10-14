package com.acme.finance.revrec.standaloneprice.ledger;

/** How screens and exports show a standalone price ledger. */
public record StandalonePriceLedgerView(
        String code,
        String name,
        String externalRef,
        String capacity,
        String discount,
        String statusLabel) {}
