package com.acme.finance.taxops.nexus.bundle;

/** Where a nexus cycle is in its life cycle. */
public enum NexusCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NexusCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
