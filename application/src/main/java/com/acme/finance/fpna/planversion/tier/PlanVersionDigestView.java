package com.acme.finance.fpna.planversion.tier;

/** How screens and exports show a plan version digest. */
public record PlanVersionDigestView(
        String code,
        String titleText,
        String priorityText,
        String timezone,
        String interestRate,
        String activeText,
        String source,
        String unitText,
        String descriptionText,
        String graceDays,
        String budget,
        String statusLabel) {}
