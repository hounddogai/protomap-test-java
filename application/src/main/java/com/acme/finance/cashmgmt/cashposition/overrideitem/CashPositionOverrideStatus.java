package com.acme.finance.cashmgmt.cashposition.overrideitem;

/** Where a cash position override is in its life cycle. */
public enum CashPositionOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CashPositionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
