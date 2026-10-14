package com.acme.finance.cashmgmt.pool.segment;

/** Where a batched pool slot is in its life cycle. */
public enum BatchedPoolSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedPoolSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
