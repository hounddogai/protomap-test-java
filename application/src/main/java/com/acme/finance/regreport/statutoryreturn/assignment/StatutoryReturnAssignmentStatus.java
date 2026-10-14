package com.acme.finance.regreport.statutoryreturn.assignment;

/** Where a statutory return assignment is in its life cycle. */
public enum StatutoryReturnAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StatutoryReturnAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
