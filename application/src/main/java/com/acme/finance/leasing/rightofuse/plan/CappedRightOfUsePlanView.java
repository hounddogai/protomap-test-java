package com.acme.finance.leasing.rightofuse.plan;

/** How screens and exports show a capped right of use plan. */
public record CappedRightOfUsePlanView(
        String code,
        String label,
        String quantityText,
        String discount,
        String rate,
        String active,
        String pinnedText,
        String updatedAt,
        String statusLabel) {}
