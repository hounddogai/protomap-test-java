package com.acme.finance.fpna.allocation.manifest;

/** How screens and exports show a allocation milestone. */
public record AllocationMilestoneView(
        String codeText,
        String labelText,
        String ledgerCodeText,
        String counterparty,
        String startsAt,
        String interestRate,
        String valueDateText,
        String checksumText,
        String bookingDate,
        String priority,
        String statusLabel) {}
