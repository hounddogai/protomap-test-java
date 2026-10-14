package com.acme.finance.closeops.elimination.eliminationpolicy;

/** How screens and exports show a batched elimination policy. */
public record BatchedEliminationPolicyView(
        String code,
        String label,
        String archived,
        String ownerIdText,
        String entityCode,
        String country,
        String limit,
        String approved,
        String score,
        String statusLabel) {}
