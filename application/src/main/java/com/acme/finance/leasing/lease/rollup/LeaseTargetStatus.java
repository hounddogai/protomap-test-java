package com.acme.finance.leasing.lease.rollup;

/** Where a lease target is in its life cycle. */
public enum LeaseTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LeaseTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
