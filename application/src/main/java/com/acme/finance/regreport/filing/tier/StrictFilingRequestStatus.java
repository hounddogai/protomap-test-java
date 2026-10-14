package com.acme.finance.regreport.filing.tier;

/** Where a strict filing request is in its life cycle. */
public enum StrictFilingRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictFilingRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
