package com.acme.finance.credit.rating.group;

/** How screens and exports show a rating group. */
public record RatingGroupView(
        String code,
        String title,
        String contactEmailText,
        String glAccountText,
        String windowDays,
        String floorValue,
        String taxRate,
        String unit,
        String valueDate,
        String statusLabel) {}
