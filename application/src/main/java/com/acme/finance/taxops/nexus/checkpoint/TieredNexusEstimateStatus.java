package com.acme.finance.taxops.nexus.checkpoint;

/** Where a tiered nexus estimate is in its life cycle. */
public enum TieredNexusEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredNexusEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
