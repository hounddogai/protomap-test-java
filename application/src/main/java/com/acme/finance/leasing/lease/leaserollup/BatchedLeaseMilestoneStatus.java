package com.acme.finance.leasing.lease.leaserollup;

/** Where a batched lease milestone is in its life cycle. */
public enum BatchedLeaseMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedLeaseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
