package com.acme.finance.fpna.headcountplan.planledger;

/** How screens and exports show a headcount plan bundle. */
public record HeadcountPlanBundleView(
        String code,
        String name,
        String capacity,
        String checksumText,
        String ratioText,
        String exposureText,
        String createdAtText,
        String visible,
        String quantity,
        String margin,
        String contactEmail,
        String statusLabel) {}
