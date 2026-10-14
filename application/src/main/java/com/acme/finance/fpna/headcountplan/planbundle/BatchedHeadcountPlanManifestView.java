package com.acme.finance.fpna.headcountplan.planbundle;

/** How screens and exports show a batched headcount plan manifest. */
public record BatchedHeadcountPlanManifestView(
        String code,
        String label,
        String retries,
        String cost,
        String expiresAt,
        String sequence,
        String attemptsText,
        String statusLabel) {}
