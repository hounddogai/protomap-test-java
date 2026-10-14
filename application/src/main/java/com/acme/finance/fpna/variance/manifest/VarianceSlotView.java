package com.acme.finance.fpna.variance.manifest;

/** How screens and exports show a variance slot. */
public record VarianceSlotView(
        String code,
        String name,
        String visibleText,
        String ledgerCodeText,
        String descriptionText,
        String versionText,
        String updatedAtText,
        String statusLabel) {}
