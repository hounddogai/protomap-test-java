package com.acme.finance.fpna.driver.rule;

/** Where a tiered driver baseline is in its life cycle. */
public enum TieredDriverBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredDriverBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
