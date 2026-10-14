package com.acme.finance.closeops.accrual.notice;

/** Where a accrual window is in its life cycle. */
public enum AccrualWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AccrualWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
