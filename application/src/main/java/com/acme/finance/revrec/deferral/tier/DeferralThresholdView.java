package com.acme.finance.revrec.deferral.tier;

/** How screens and exports show a deferral threshold. */
public record DeferralThresholdView(
        String code,
        String title,
        String entityCode,
        String counterparty,
        String exposureText,
        String statusLabel) {}
