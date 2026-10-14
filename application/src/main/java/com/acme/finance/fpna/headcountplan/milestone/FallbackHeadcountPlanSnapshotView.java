package com.acme.finance.fpna.headcountplan.milestone;

/** How screens and exports show a fallback headcount plan snapshot. */
public record FallbackHeadcountPlanSnapshotView(
        String codeText,
        String nameText,
        String retriesText,
        String ratio,
        String entityCodeText,
        String updatedAt,
        String statusLabel) {}
