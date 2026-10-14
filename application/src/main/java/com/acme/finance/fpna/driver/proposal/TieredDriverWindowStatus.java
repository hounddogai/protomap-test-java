package com.acme.finance.fpna.driver.proposal;

/** Where a tiered driver window is in its life cycle. */
public enum TieredDriverWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredDriverWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
