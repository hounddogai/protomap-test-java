package com.acme.finance.revrec.performanceobligation.segment;

/** Where a performance obligation segment is in its life cycle. */
public enum PerformanceObligationSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PerformanceObligationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
