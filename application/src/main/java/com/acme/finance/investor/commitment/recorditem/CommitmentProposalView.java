package com.acme.finance.investor.commitment.recorditem;

/** How screens and exports show a commitment proposal. */
public record CommitmentProposalView(
        String codeText,
        String titleText,
        String priority,
        String bookingDate,
        String valueDateText,
        String windowDays,
        String entityCodeText,
        String ownerIdText,
        String interestRate,
        String floorValueText,
        String statusLabel) {}
