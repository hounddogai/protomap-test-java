package com.acme.finance.credit.rating.budget;

/** How screens and exports show a batched rating budget. */
public record BatchedRatingBudgetView(
        String code,
        String label,
        String descriptionText,
        String activeText,
        String approved,
        String limitText,
        String createdAt,
        String priorityText,
        String statusLabel) {}
