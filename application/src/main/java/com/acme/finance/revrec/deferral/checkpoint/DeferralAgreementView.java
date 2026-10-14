package com.acme.finance.revrec.deferral.checkpoint;

/** How screens and exports show a deferral agreement. */
public record DeferralAgreementView(
        String codeText,
        String name,
        String segmentText,
        String attempts,
        String approvalLimit,
        String limit,
        String cost,
        String weight,
        String labelText,
        String statusLabel) {}
