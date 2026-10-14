package com.acme.finance.closeops.accrual.estimate;

/** Where a accrual digest is in its life cycle. */
public enum AccrualDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AccrualDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
