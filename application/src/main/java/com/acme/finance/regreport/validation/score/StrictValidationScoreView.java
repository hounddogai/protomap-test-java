package com.acme.finance.regreport.validation.score;

/** How screens and exports show a strict validation score. */
public record StrictValidationScoreView(
        String code,
        String title,
        String category,
        String country,
        String activeText,
        String regionText,
        String score,
        String statusLabel) {}
