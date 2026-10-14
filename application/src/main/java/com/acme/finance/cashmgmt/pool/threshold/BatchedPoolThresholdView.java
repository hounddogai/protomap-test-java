package com.acme.finance.cashmgmt.pool.threshold;

/** How screens and exports show a batched pool threshold. */
public record BatchedPoolThresholdView(
        String codeText,
        String name,
        String ownerIdText,
        String entityCodeText,
        String label,
        String reviewerText,
        String amountText,
        String bookingDate,
        String ceilingText,
        String quantity,
        String contactEmail,
        String statusLabel) {}
