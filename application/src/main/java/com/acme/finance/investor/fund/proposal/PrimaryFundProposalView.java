package com.acme.finance.investor.fund.proposal;

/** How screens and exports show a primary fund proposal. */
public record PrimaryFundProposalView(
        String codeText,
        String title,
        String active,
        String ownerId,
        String segment,
        String checksumText,
        String quantity,
        String statusLabel) {}
