package com.acme.finance.revrec.standaloneprice.checkpoint;

/** How screens and exports show a standalone price checkpoint. */
public record StandalonePriceCheckpointView(
        String code,
        String nameText,
        String attemptsText,
        String contactEmail,
        String startsAt,
        String entityCode,
        String revision,
        String statusLabel) {}
