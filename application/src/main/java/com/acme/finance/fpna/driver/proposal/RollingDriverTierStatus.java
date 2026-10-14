package com.acme.finance.fpna.driver.proposal;

/** Where a rolling driver tier is in its life cycle. */
public enum RollingDriverTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingDriverTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
