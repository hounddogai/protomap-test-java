package com.acme.finance.fpna.driver.rule;

/** Where a capped driver override is in its life cycle. */
public enum CappedDriverOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedDriverOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
