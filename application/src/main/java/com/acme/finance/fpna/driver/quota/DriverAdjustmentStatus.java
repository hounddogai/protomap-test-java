package com.acme.finance.fpna.driver.quota;

/** Where a driver adjustment is in its life cycle. */
public enum DriverAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DriverAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
