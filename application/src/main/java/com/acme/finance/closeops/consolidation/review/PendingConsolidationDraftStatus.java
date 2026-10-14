package com.acme.finance.closeops.consolidation.review;

/** Where a pending consolidation draft is in its life cycle. */
public enum PendingConsolidationDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingConsolidationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
