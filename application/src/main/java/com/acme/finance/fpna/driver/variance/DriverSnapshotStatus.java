package com.acme.finance.fpna.driver.variance;

/** Where a driver snapshot is in its life cycle. */
public enum DriverSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DriverSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
