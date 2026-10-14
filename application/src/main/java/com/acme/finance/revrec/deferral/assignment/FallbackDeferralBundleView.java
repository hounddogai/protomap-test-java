package com.acme.finance.revrec.deferral.assignment;

/** How screens and exports show a fallback deferral bundle. */
public record FallbackDeferralBundleView(
        String code,
        String title,
        String durationMinutes,
        String taxRate,
        String channel,
        String endsAt,
        String weight,
        String pinned,
        String statusLabel) {}
