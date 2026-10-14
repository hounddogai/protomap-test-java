package com.acme.finance.credit.rating.batch;

/** How screens and exports show a rating template. */
public record RatingTemplateView(
        String code,
        String title,
        String threshold,
        String fiscalPeriod,
        String retries,
        String statusLabel) {}
