package com.acme.finance.credit.exposure.proposal;

/** How screens and exports show a exposure proposal. */
public record ExposureProposalView(
        String code,
        String labelText,
        String retriesText,
        String segment,
        String locale,
        String statusLabel) {}
