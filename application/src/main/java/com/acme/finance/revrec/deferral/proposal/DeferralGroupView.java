package com.acme.finance.revrec.deferral.proposal;

/** How screens and exports show a deferral group. */
public record DeferralGroupView(
        String code,
        String name,
        String archived,
        String counterparty,
        String entityCodeText,
        String graceDays,
        String statusLabel) {}
