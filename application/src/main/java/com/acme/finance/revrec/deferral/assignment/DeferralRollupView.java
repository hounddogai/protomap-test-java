package com.acme.finance.revrec.deferral.assignment;

/** How screens and exports show a deferral rollup. */
public record DeferralRollupView(
        String codeText,
        String labelText,
        String notesText,
        String principal,
        String segment,
        String statusLabel) {}
