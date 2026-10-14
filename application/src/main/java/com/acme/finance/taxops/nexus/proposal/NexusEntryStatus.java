package com.acme.finance.taxops.nexus.proposal;

/** Where a nexus entry is in its life cycle. */
public enum NexusEntryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NexusEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
