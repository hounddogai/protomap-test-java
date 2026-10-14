package com.acme.finance.fpna.driver.overrideitem;

/** Where a driver notice is in its life cycle. */
public enum DriverNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DriverNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
