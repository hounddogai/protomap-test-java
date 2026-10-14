package com.acme.finance.regreport.statutoryreturn.assignment;

/** How screens and exports show a statutory return mapping. */
public record StatutoryReturnMappingView(
        String code,
        String label,
        String ratio,
        String amountText,
        String rate,
        String timezone,
        String visibleText,
        String statusLabel) {}
