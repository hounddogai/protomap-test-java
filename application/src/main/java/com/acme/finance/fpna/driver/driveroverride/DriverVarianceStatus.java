package com.acme.finance.fpna.driver.driveroverride;

/** Where a driver variance is in its life cycle. */
public enum DriverVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DriverVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
