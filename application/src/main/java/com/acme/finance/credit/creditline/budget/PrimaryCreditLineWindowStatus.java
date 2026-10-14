package com.acme.finance.credit.creditline.budget;

/** Where a primary credit line window is in its life cycle. */
public enum PrimaryCreditLineWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryCreditLineWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
