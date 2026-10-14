package com.acme.finance.revrec.deferral.slot;

/** How screens and exports show a deferral override. */
public record DeferralOverrideView(
        String code,
        String labelText,
        String ceilingText,
        String minimumText,
        String notes,
        String budget,
        String graceDays,
        String attempts,
        String statusLabel) {}
