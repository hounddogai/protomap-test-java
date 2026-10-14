package com.acme.finance.credit.covenant.metric;

/** Where a covenant metric is in its life cycle. */
public enum CovenantMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CovenantMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
