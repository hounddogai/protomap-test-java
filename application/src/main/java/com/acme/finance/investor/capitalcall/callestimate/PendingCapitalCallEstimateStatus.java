package com.acme.finance.investor.capitalcall.callestimate;

/** Where a pending capital call estimate is in its life cycle. */
public enum PendingCapitalCallEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingCapitalCallEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
