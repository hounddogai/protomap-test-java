package com.acme.finance.fpna.driver.window;

/** Where a strict driver window is in its life cycle. */
public enum StrictDriverWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictDriverWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
