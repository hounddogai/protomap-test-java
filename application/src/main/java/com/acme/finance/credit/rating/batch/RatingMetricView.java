package com.acme.finance.credit.rating.batch;

/** How screens and exports show a rating metric. */
public record RatingMetricView(
        String codeText,
        String name,
        String startsAt,
        String endsAt,
        String interestRateText,
        String entityCode,
        String floorValue,
        String attempts,
        String quantity,
        String active,
        String approved,
        String statusLabel) {}
