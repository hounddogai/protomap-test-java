package com.acme.finance.investor.capitalcall.window;

/** Where a capital call assignment is in its life cycle. */
public enum CapitalCallAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CapitalCallAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
