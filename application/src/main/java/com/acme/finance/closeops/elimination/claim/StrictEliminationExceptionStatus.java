package com.acme.finance.closeops.elimination.claim;

/** Where a strict elimination exception is in its life cycle. */
public enum StrictEliminationExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictEliminationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
