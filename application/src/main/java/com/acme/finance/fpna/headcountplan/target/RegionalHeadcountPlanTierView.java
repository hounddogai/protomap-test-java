package com.acme.finance.fpna.headcountplan.target;

/** How screens and exports show a regional headcount plan tier. */
public record RegionalHeadcountPlanTierView(
        String code,
        String name,
        String countryText,
        String contactEmail,
        String channel,
        String priority,
        String statusLabel) {}
