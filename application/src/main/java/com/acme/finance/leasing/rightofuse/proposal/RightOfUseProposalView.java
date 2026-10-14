package com.acme.finance.leasing.rightofuse.proposal;

/** How screens and exports show a right of use proposal. */
public record RightOfUseProposalView(
        String code,
        String name,
        String interestRate,
        String entityCode,
        String quantityText,
        String ledgerCode,
        String contactEmail,
        String bookingDate,
        String statusLabel) {}
