package com.acme.finance.leasing.rightofuse.metric;

/** Where a weighted right of use metric is in its life cycle. */
public enum WeightedRightOfUseMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedRightOfUseMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
