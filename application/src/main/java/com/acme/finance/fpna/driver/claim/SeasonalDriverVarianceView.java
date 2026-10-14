package com.acme.finance.fpna.driver.claim;

/** How screens and exports show a seasonal driver variance. */
public record SeasonalDriverVarianceView(
        String code,
        String title,
        String startsAt,
        String expiresAtText,
        String glAccount,
        String region,
        String version,
        String maximum,
        String statusLabel) {}
