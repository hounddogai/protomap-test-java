package com.acme.finance.cashmgmt.sweep.score;

/** Where a sweep proposal is in its life cycle. */
public enum SweepProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SweepProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
