package com.acme.finance.taxops.taxreturn.preference;

/** How screens and exports show a strict tax return preference. */
public record StrictTaxReturnPreferenceView(
        String codeText,
        String name,
        String category,
        String ownerId,
        String amountText,
        String quantityText,
        String principal,
        String statusLabel) {}
