package com.acme.finance.revrec.deferral.overrideitem;

/** How screens and exports show a fallback deferral override. */
public record FallbackDeferralOverrideView(
        String code,
        String name,
        String durationMinutes,
        String createdAt,
        String ownerId,
        String entityCode,
        String expiresAtText,
        String title,
        String description,
        String statusLabel) {}
