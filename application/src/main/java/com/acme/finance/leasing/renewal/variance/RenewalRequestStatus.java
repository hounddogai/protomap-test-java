package com.acme.finance.leasing.renewal.variance;

/** Where a renewal request is in its life cycle. */
public enum RenewalRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RenewalRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
