package com.acme.finance.leasing.lease.budget;

/** Where a batched lease notice is in its life cycle. */
public enum BatchedLeaseNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedLeaseNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
