package com.acme.finance.revrec.performanceobligation.mapping;

/** Where a strict performance obligation plan is in its life cycle. */
public enum StrictPerformanceObligationPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictPerformanceObligationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
