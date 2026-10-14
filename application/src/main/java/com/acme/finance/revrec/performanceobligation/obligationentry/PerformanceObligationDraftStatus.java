package com.acme.finance.revrec.performanceobligation.obligationentry;

/** Where a performance obligation draft is in its life cycle. */
public enum PerformanceObligationDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PerformanceObligationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
