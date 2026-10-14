package com.acme.finance.fpna.headcountplan.draft;

/** How screens and exports show a fallback headcount plan draft. */
public record FallbackHeadcountPlanDraftView(
        String code,
        String titleText,
        String visible,
        String attempts,
        String principalText,
        String pinned,
        String cost,
        String statusLabel) {}
