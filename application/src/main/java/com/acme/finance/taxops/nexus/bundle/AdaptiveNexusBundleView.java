package com.acme.finance.taxops.nexus.bundle;

/** How screens and exports show a adaptive nexus bundle. */
public record AdaptiveNexusBundleView(
        String code,
        String labelText,
        String versionText,
        String externalRef,
        String discountText,
        String checksum,
        String tenorDays,
        String ownerId,
        String quantity,
        String country,
        String statusLabel) {}
