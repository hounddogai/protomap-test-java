package com.acme.finance.closeops.accrual.estimate;

/** Where a accrual bundle is in its life cycle. */
public enum AccrualBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AccrualBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
