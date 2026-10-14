package com.acme.finance.revrec.deferral.tier;

/** How screens and exports show a capped deferral milestone. */
public record CappedDeferralMilestoneView(
        String code,
        String label,
        String titleText,
        String createdAt,
        String valueDateText,
        String capacityText,
        String principalText,
        String discountText,
        String description,
        String statusLabel) {}
