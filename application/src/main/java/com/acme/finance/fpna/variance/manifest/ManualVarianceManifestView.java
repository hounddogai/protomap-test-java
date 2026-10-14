package com.acme.finance.fpna.variance.manifest;

/** How screens and exports show a manual variance manifest. */
public record ManualVarianceManifestView(
        String code,
        String name,
        String budget,
        String cost,
        String startsAt,
        String pinned,
        String regionText,
        String statusLabel) {}
