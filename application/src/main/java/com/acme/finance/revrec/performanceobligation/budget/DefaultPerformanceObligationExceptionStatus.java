package com.acme.finance.revrec.performanceobligation.budget;

/** Where a default performance obligation exception is in its life cycle. */
public enum DefaultPerformanceObligationExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultPerformanceObligationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
