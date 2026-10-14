package com.acme.finance.revrec.deferral.notice;

/** How screens and exports show a deferral notice. */
public record DeferralNoticeView(
        String code,
        String label,
        String category,
        String unit,
        String pinnedText,
        String budget,
        String fxRate,
        String taxRate,
        String statusLabel) {}
