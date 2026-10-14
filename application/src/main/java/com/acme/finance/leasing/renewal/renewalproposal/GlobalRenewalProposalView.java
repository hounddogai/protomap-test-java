package com.acme.finance.leasing.renewal.renewalproposal;

/** How screens and exports show a global renewal proposal. */
public record GlobalRenewalProposalView(
        String code,
        String name,
        String country,
        String region,
        String source,
        String principal,
        String statusLabel) {}
