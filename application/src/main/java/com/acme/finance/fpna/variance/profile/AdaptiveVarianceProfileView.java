package com.acme.finance.fpna.variance.profile;

/** How screens and exports show a adaptive variance profile. */
public record AdaptiveVarianceProfileView(
        String code,
        String nameText,
        String entityCode,
        String timezone,
        String contactEmail,
        String minimum,
        String counterparty,
        String statusLabel) {}
