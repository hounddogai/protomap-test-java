package com.acme.finance.credit.creditline.score;

/** Where a legacy credit line assignment is in its life cycle. */
public enum LegacyCreditLineAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyCreditLineAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
