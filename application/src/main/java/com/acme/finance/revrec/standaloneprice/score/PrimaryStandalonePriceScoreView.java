package com.acme.finance.revrec.standaloneprice.score;

/** How screens and exports show a primary standalone price score. */
public record PrimaryStandalonePriceScoreView(
        String code,
        String labelText,
        String description,
        String attemptsText,
        String archived,
        String quantityText,
        String createdAt,
        String score,
        String statusLabel) {}
