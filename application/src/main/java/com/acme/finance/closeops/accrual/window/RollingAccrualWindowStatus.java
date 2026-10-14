package com.acme.finance.closeops.accrual.window;

/** Where a rolling accrual window is in its life cycle. */
public enum RollingAccrualWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingAccrualWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
