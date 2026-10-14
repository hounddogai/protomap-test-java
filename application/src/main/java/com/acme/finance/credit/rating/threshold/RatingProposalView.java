package com.acme.finance.credit.rating.threshold;

/** How screens and exports show a rating proposal. */
public record RatingProposalView(
        String code,
        String name,
        String ratio,
        String principalText,
        String quantity,
        String activeText,
        String approved,
        String statusLabel) {}
