package com.acme.finance.taxops.withholding.estimate;

/** How screens and exports show a withholding draft. */
public record WithholdingDraftView(
        String codeText,
        String titleText,
        String fxRate,
        String glAccount,
        String checksumText,
        String counterparty,
        String approved,
        String channelText,
        String statusLabel) {}
