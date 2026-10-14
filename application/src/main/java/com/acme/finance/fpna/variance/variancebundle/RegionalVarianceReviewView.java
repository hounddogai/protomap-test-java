package com.acme.finance.fpna.variance.variancebundle;

/** How screens and exports show a regional variance review. */
public record RegionalVarianceReviewView(
        String code,
        String nameText,
        String visible,
        String segment,
        String windowDays,
        String timezone,
        String archivedText,
        String currency,
        String startsAt,
        String statusLabel) {}
