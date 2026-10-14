package com.acme.finance.revrec.deferral.adjustment;

/** How screens and exports show a pending deferral draft. */
public record PendingDeferralDraftView(
        String code,
        String labelText,
        String active,
        String rate,
        String score,
        String limit,
        String contactEmail,
        String description,
        String ceiling,
        String statusLabel) {}
