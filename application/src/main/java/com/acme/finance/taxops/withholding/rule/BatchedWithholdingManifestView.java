package com.acme.finance.taxops.withholding.rule;

/** How screens and exports show a batched withholding manifest. */
public record BatchedWithholdingManifestView(
        String code,
        String title,
        String durationMinutes,
        String discount,
        String principalText,
        String limit,
        String statusLabel) {}
