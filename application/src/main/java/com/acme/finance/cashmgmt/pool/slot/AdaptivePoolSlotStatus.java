package com.acme.finance.cashmgmt.pool.slot;

/** Where a adaptive pool slot is in its life cycle. */
public enum AdaptivePoolSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptivePoolSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
