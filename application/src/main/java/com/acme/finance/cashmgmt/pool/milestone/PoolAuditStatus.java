package com.acme.finance.cashmgmt.pool.milestone;

/** Where a pool audit is in its life cycle. */
public enum PoolAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PoolAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
