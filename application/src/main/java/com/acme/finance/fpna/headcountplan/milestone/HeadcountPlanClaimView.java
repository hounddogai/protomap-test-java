package com.acme.finance.fpna.headcountplan.milestone;

/** How screens and exports show a headcount plan claim. */
public record HeadcountPlanClaimView(
        String codeText,
        String label,
        String channel,
        String counterparty,
        String costCenterText,
        String locale,
        String summary,
        String quantityText,
        String statusLabel) {}
