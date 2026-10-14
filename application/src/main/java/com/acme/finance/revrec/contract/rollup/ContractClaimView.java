package com.acme.finance.revrec.contract.rollup;

/** How screens and exports show a contract claim. */
public record ContractClaimView(
        String code,
        String title,
        String ceilingText,
        String notesText,
        String bookingDate,
        String statusLabel) {}
