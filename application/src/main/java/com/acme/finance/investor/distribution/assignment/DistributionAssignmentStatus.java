package com.acme.finance.investor.distribution.assignment;

/** Where a distribution assignment is in its life cycle. */
public enum DistributionAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
