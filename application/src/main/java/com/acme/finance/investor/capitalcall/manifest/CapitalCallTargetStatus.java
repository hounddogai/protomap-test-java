package com.acme.finance.investor.capitalcall.manifest;

/** Where a capital call target is in its life cycle. */
public enum CapitalCallTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CapitalCallTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
