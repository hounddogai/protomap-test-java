package com.acme.finance.revrec.standaloneprice.score;

/** How screens and exports show a standalone price policy. */
public record StandalonePricePolicyView(
        String codeText,
        String nameText,
        String bookingDate,
        String notesText,
        String windowDaysText,
        String statusLabel) {}
