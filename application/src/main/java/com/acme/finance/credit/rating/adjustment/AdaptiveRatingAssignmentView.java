package com.acme.finance.credit.rating.adjustment;

/** How screens and exports show a adaptive rating assignment. */
public record AdaptiveRatingAssignmentView(
        String code,
        String label,
        String visible,
        String approved,
        String interestRate,
        String retries,
        String margin,
        String floorValue,
        String weight,
        String statusLabel) {}
