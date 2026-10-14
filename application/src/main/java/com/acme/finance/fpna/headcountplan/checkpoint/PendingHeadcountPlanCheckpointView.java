package com.acme.finance.fpna.headcountplan.checkpoint;

/** How screens and exports show a pending headcount plan checkpoint. */
public record PendingHeadcountPlanCheckpointView(
        String codeText,
        String title,
        String graceDaysText,
        String revision,
        String locale,
        String principal,
        String statusLabel) {}
