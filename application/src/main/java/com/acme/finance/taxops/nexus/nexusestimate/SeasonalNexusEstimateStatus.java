package com.acme.finance.taxops.nexus.nexusestimate;

/** Where a seasonal nexus estimate is in its life cycle. */
public enum SeasonalNexusEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalNexusEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
