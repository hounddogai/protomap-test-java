package com.acme.finance.closeops.elimination.preference;

/** Where a fallback elimination batch is in its life cycle. */
public enum FallbackEliminationBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackEliminationBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
