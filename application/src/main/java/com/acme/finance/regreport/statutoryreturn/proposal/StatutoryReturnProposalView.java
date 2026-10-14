package com.acme.finance.regreport.statutoryreturn.proposal;

/** How screens and exports show a statutory return proposal. */
public record StatutoryReturnProposalView(
        String code,
        String title,
        String source,
        String capacity,
        String timezone,
        String checksumText,
        String fiscalPeriod,
        String currency,
        String updatedAt,
        String limit,
        String entityCode,
        String statusLabel) {}
