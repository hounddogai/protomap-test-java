package com.acme.finance.fpna.driver.overrideitem;

/** Where a driver baseline is in its life cycle. */
public enum DriverBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DriverBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
