package com.acme.finance.revrec.performanceobligation.exception;

/** Where a global performance obligation exception is in its life cycle. */
public enum GlobalPerformanceObligationExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalPerformanceObligationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
