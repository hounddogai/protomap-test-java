package com.acme.finance.credit.limitbreach.review;

/** How screens and exports show a limit breach review. */
public record LimitBreachReviewView(
        String code,
        String label,
        String channel,
        String quantity,
        String floorValue,
        String entityCode,
        String counterpartyText,
        String batchSizeText,
        String statusLabel) {}
