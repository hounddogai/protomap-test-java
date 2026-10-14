package com.acme.finance.taxops.taxreturn.preference;

/** How screens and exports show a tax return proposal. */
public record TaxReturnProposalView(
        String code,
        String nameText,
        String counterparty,
        String sequence,
        String quantityText,
        String interestRate,
        String summaryText,
        String budget,
        String weightText,
        String statusLabel) {}
