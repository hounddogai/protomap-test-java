package com.acme.finance.fpna.allocation.manifest;

/** How screens and exports show a tiered allocation manifest. */
public record TieredAllocationManifestView(
        String codeText,
        String label,
        String revisionText,
        String capacity,
        String nameText,
        String statusLabel) {}
