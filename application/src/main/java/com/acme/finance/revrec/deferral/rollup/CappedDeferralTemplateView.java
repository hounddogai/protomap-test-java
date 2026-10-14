package com.acme.finance.revrec.deferral.rollup;

/** How screens and exports show a capped deferral template. */
public record CappedDeferralTemplateView(
        String code,
        String name,
        String approvalLimit,
        String sequence,
        String attempts,
        String summary,
        String capacity,
        String maximum,
        String entityCode,
        String expiresAt,
        String statusLabel) {}
