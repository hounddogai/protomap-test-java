package com.acme.finance.investor.capitalcall.forecast;

/** Where a capital call override is in its life cycle. */
public enum CapitalCallOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CapitalCallOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
