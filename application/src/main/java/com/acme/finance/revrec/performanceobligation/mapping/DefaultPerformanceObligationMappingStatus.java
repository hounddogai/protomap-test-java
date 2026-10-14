package com.acme.finance.revrec.performanceobligation.mapping;

/** Where a default performance obligation mapping is in its life cycle. */
public enum DefaultPerformanceObligationMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultPerformanceObligationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
