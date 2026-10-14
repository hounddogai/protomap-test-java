package com.acme.finance.revrec.standaloneprice.draft;

/** How screens and exports show a batched standalone price preference. */
public record BatchedStandalonePricePreferenceView(
        String codeText,
        String labelText,
        String maximumText,
        String sequence,
        String windowDays,
        String amount,
        String statusLabel) {}
