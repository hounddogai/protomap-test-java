package com.acme.finance.revrec.deferral.schedule;

/** How screens and exports show a global deferral batch. */
public record GlobalDeferralBatchView(
        String codeText,
        String labelText,
        String visibleText,
        String contactEmail,
        String segment,
        String updatedAtText,
        String startsAtText,
        String fiscalPeriod,
        String statusLabel) {}
