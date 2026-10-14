package com.acme.finance.fpna.driver.metric;

/** Where a driver target is in its life cycle. */
public enum DriverTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DriverTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
