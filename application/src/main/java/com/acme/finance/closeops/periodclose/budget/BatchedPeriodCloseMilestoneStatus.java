package com.acme.finance.closeops.periodclose.budget;

/** Where a batched period close milestone is in its life cycle. */
public enum BatchedPeriodCloseMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedPeriodCloseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
