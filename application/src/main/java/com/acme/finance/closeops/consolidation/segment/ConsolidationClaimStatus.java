package com.acme.finance.closeops.consolidation.segment;

/** Where a consolidation claim is in its life cycle. */
public enum ConsolidationClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ConsolidationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
