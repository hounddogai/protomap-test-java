package com.acme.finance.credit.exposure.group;

/** How screens and exports show a exposure policy. */
public record ExposurePolicyView(
        String code,
        String name,
        String tenorDays,
        String expiresAtText,
        String checksum,
        String statusLabel) {}
