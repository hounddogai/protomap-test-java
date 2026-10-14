package com.acme.finance.revrec.standaloneprice.manifest;

/** How screens and exports show a capped standalone price claim. */
public record CappedStandalonePriceClaimView(
        String code,
        String name,
        String startsAtText,
        String summary,
        String timezone,
        String discount,
        String entityCode,
        String pinned,
        String statusLabel) {}
