package com.acme.finance.fpna.planversion.tier;

/** How screens and exports show a capped plan version item. */
public record CappedPlanVersionItemView(
        String code,
        String label,
        String principal,
        String glAccount,
        String sourceText,
        String region,
        String rateText,
        String statusLabel) {}
