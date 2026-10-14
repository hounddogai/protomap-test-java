package com.acme.finance.fpna.driver.driveroverride;

/** Where a driver window is in its life cycle. */
public enum DriverWindowStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DriverWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
