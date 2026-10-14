package com.acme.finance.fpna.driver.metric;

/** Where a adaptive driver baseline is in its life cycle. */
public enum AdaptiveDriverBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveDriverBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
