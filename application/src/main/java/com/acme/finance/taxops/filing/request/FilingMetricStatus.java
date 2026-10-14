package com.acme.finance.taxops.filing.request;

/** Where a filing metric is in its life cycle. */
public enum FilingMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FilingMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
