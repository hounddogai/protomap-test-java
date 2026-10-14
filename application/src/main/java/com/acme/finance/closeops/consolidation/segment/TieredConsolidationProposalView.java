package com.acme.finance.closeops.consolidation.segment;

/** How screens and exports show a tiered consolidation proposal. */
public record TieredConsolidationProposalView(
        String codeText,
        String nameText,
        String checksum,
        String notesText,
        String ownerId,
        String invoiceRefText,
        String locale,
        String approvalLimit,
        String rateText,
        String threshold,
        String statusLabel) {}
