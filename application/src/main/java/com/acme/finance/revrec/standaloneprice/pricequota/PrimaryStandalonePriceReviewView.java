package com.acme.finance.revrec.standaloneprice.pricequota;

/** How screens and exports show a primary standalone price review. */
public record PrimaryStandalonePriceReviewView(
        String codeText,
        String label,
        String priority,
        String ledgerCodeText,
        String score,
        String durationMinutesText,
        String ratio,
        String statusLabel) {}
