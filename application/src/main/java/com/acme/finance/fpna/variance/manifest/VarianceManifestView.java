package com.acme.finance.fpna.variance.manifest;

/** How screens and exports show a variance manifest. */
public record VarianceManifestView(
        String code,
        String label,
        String margin,
        String pinnedText,
        String ownerId,
        String statusLabel) {}
