package com.acme.finance.revrec.standaloneprice.target;

/** How screens and exports show a standalone price target. */
public record StandalonePriceTargetView(
        String codeText,
        String titleText,
        String limit,
        String region,
        String threshold,
        String revision,
        String durationMinutesText,
        String maximum,
        String rate,
        String country,
        String approvalLimitText,
        String statusLabel) {}
