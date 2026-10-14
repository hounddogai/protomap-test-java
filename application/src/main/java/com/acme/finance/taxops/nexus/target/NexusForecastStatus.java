package com.acme.finance.taxops.nexus.target;

/** Where a nexus forecast is in its life cycle. */
public enum NexusForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    NexusForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
