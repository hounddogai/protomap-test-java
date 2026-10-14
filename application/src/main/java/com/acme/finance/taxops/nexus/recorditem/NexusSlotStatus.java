package com.acme.finance.taxops.nexus.recorditem;

/** Where a nexus slot is in its life cycle. */
public enum NexusSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NexusSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
