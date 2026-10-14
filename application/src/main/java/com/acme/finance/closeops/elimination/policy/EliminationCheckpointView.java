package com.acme.finance.closeops.elimination.policy;

/** How screens and exports show a elimination checkpoint. */
public record EliminationCheckpointView(
        String code,
        String title,
        String windowDays,
        String costCenter,
        String principal,
        String reviewer,
        String ownerId,
        String bookingDate,
        String amount,
        String statusLabel) {}
