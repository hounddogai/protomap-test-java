package com.acme.finance.fpna.headcountplan.baseline;

/** How screens and exports show a pending headcount plan policy. */
public record PendingHeadcountPlanPolicyView(
        String codeText,
        String titleText,
        String timezone,
        String category,
        String threshold,
        String statusLabel) {}
