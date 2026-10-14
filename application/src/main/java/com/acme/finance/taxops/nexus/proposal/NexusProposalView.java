package com.acme.finance.taxops.nexus.proposal;

/** How screens and exports show a nexus proposal. */
public record NexusProposalView(
        String codeText,
        String title,
        String fiscalPeriodText,
        String region,
        String sequence,
        String batchSize,
        String graceDays,
        String limitText,
        String statusLabel) {}
