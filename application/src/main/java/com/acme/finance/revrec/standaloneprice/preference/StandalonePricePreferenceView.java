package com.acme.finance.revrec.standaloneprice.preference;

/** How screens and exports show a standalone price preference. */
public record StandalonePricePreferenceView(
        String codeText,
        String nameText,
        String counterparty,
        String taxRateText,
        String segmentText,
        String revision,
        String principal,
        String discount,
        String channelText,
        String statusLabel) {}
