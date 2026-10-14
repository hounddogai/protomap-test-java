package com.acme.finance.credit.covenant.threshold;

/** Where a strict covenant threshold is in its life cycle. */
public enum StrictCovenantThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictCovenantThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
