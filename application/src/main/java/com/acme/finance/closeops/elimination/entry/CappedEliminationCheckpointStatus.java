package com.acme.finance.closeops.elimination.entry;

/** Where a capped elimination checkpoint is in its life cycle. */
public enum CappedEliminationCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedEliminationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
