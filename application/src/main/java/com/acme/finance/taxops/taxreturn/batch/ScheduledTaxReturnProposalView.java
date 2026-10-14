package com.acme.finance.taxops.taxreturn.batch;

/** How screens and exports show a scheduled tax return proposal. */
public record ScheduledTaxReturnProposalView(
        String code,
        String title,
        String counterparty,
        String maximum,
        String batchSize,
        String amount,
        String statusLabel) {}
