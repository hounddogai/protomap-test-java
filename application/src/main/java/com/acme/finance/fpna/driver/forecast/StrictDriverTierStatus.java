package com.acme.finance.fpna.driver.forecast;

/** Where a strict driver tier is in its life cycle. */
public enum StrictDriverTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictDriverTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
