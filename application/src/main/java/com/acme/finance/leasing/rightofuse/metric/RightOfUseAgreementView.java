package com.acme.finance.leasing.rightofuse.metric;

/** How screens and exports show a right of use agreement. */
public record RightOfUseAgreementView(
        String code,
        String label,
        String regionText,
        String updatedAt,
        String endsAtText,
        String approved,
        String name,
        String capacityText,
        String batchSize,
        String statusLabel) {}
