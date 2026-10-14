package com.acme.finance.revrec.deferral.slot;

/** How screens and exports show a deferral slot. */
public record DeferralSlotView(
        String code,
        String title,
        String approvedText,
        String segment,
        String unitText,
        String quantity,
        String statusLabel) {}
