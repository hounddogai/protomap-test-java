package com.acme.finance.investor.capitalcall.estimate;

/** Where a capital call checkpoint is in its life cycle. */
public enum CapitalCallCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CapitalCallCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
