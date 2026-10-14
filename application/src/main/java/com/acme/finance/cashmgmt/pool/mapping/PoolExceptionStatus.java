package com.acme.finance.cashmgmt.pool.mapping;

/** Where a pool exception is in its life cycle. */
public enum PoolExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PoolExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
