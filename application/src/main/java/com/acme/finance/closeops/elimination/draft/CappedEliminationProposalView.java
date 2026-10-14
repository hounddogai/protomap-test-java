package com.acme.finance.closeops.elimination.draft;

/** How screens and exports show a capped elimination proposal. */
public record CappedEliminationProposalView(
        String code,
        String name,
        String cost,
        String retries,
        String updatedAtText,
        String floorValue,
        String ownerId,
        String statusLabel) {}
