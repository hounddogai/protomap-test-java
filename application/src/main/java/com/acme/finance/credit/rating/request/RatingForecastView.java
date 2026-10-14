package com.acme.finance.credit.rating.request;

/** How screens and exports show a rating forecast. */
public record RatingForecastView(
        String codeText,
        String label,
        String batchSize,
        String counterparty,
        String fiscalPeriod,
        String startsAt,
        String timezone,
        String pinned,
        String ledgerCode,
        String statusLabel) {}
