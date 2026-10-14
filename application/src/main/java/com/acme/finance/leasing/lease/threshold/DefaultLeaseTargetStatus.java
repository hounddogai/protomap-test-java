package com.acme.finance.leasing.lease.threshold;

/** Where a default lease target is in its life cycle. */
public enum DefaultLeaseTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultLeaseTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
