package com.acme.finance.fpna.driver.plan;

/** Where a fallback driver target is in its life cycle. */
public enum FallbackDriverTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackDriverTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
