package com.acme.finance.investor.commitment.audit;

/** How screens and exports show a commitment claim. */
public record CommitmentClaimView(
        String code,
        String title,
        String ceiling,
        String principal,
        String createdAt,
        String ownerId,
        String bookingDate,
        String statusLabel) {}
