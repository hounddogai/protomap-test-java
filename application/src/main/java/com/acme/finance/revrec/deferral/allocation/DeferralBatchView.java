package com.acme.finance.revrec.deferral.allocation;

/** How screens and exports show a deferral batch. */
public record DeferralBatchView(
        String code,
        String nameText,
        String budgetText,
        String sequence,
        String externalRefText,
        String ratio,
        String priority,
        String statusLabel) {}
