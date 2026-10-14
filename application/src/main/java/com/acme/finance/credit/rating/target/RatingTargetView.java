package com.acme.finance.credit.rating.target;

/** How screens and exports show a rating target. */
public record RatingTargetView(
        String code,
        String label,
        String maximum,
        String priorityText,
        String glAccount,
        String statusLabel) {}
