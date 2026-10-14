package com.acme.finance.fpna.driver.rule;

/** How screens and exports show a strict driver ledger. */
public record StrictDriverLedgerView(
        String codeText,
        String title,
        String approved,
        String cost,
        String channelText,
        String costCenter,
        String visible,
        String exposure,
        String statusLabel) {}
