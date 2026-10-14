package com.acme.finance.cashmgmt.pool.mapping;

/** Where a pool mapping is in its life cycle. */
public enum PoolMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PoolMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
