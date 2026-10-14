package com.acme.finance.cashmgmt.cashposition.request;

/** Where a cash position target is in its life cycle. */
public enum CashPositionTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CashPositionTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
