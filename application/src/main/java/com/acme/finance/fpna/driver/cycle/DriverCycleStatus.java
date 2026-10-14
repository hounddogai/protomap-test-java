package com.acme.finance.fpna.driver.cycle;

/** Where a driver cycle is in its life cycle. */
public enum DriverCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DriverCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
