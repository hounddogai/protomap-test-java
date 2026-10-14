package com.acme.finance.revrec.deferral.reservation;

/** How screens and exports show a deferral exception. */
public record DeferralExceptionView(
        String code,
        String label,
        String active,
        String name,
        String priority,
        String sequence,
        String amountText,
        String approved,
        String scoreText,
        String statusLabel) {}
