package com.acme.finance.revrec.contract.ledger;

/** How screens and exports show a adaptive contract record. */
public record AdaptiveContractRecordView(
        String codeText,
        String nameText,
        String attemptsText,
        String threshold,
        String discount,
        String weight,
        String pinnedText,
        String statusLabel) {}
