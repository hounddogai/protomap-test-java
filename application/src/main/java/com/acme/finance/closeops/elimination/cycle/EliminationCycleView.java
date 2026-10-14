package com.acme.finance.closeops.elimination.cycle;

/** How screens and exports show a elimination cycle. */
public record EliminationCycleView(
        String code,
        String labelText,
        String exposure,
        String sourceText,
        String externalRef,
        String statusLabel) {}
