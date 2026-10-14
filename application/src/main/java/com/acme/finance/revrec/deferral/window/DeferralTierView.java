package com.acme.finance.revrec.deferral.window;

/** How screens and exports show a deferral tier. */
public record DeferralTierView(
        String code,
        String title,
        String glAccount,
        String amount,
        String sequenceText,
        String channel,
        String statusLabel) {}
