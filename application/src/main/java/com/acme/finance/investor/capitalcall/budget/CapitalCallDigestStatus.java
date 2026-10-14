package com.acme.finance.investor.capitalcall.budget;

/** Where a capital call digest is in its life cycle. */
public enum CapitalCallDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CapitalCallDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
