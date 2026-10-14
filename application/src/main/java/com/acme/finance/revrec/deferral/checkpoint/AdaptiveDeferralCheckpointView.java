package com.acme.finance.revrec.deferral.checkpoint;

/** How screens and exports show a adaptive deferral checkpoint. */
public record AdaptiveDeferralCheckpointView(
        String codeText,
        String titleText,
        String threshold,
        String source,
        String summaryText,
        String fiscalPeriod,
        String statusLabel) {}
