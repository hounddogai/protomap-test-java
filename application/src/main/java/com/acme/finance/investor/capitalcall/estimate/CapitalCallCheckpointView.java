package com.acme.finance.investor.capitalcall.estimate;

/** How screens and exports show a capital call checkpoint. */
public record CapitalCallCheckpointView(
        String code,
        String labelText,
        String nameText,
        String fxRate,
        String visibleText,
        String statusLabel) {}
