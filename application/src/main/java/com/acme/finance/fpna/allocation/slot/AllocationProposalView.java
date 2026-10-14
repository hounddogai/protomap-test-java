package com.acme.finance.fpna.allocation.slot;

/** How screens and exports show a allocation proposal. */
public record AllocationProposalView(
        String codeText,
        String name,
        String externalRef,
        String active,
        String version,
        String invoiceRef,
        String ceilingText,
        String counterpartyText,
        String approvalLimit,
        String source,
        String statusLabel) {}
