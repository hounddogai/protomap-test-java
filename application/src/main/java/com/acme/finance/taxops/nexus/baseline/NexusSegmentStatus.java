package com.acme.finance.taxops.nexus.baseline;

/** Where a nexus segment is in its life cycle. */
public enum NexusSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NexusSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
