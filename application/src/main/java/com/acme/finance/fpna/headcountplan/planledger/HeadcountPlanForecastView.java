package com.acme.finance.fpna.headcountplan.planledger;

/** How screens and exports show a headcount plan forecast. */
public record HeadcountPlanForecastView(
        String code,
        String name,
        String floorValue,
        String checksumText,
        String amount,
        String region,
        String createdAt,
        String ceiling,
        String expiresAt,
        String version,
        String statusLabel) {}
