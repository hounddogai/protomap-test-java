package com.acme.finance.investor.nav.batch;

/** Where a capped nav profile is in its life cycle. */
public enum CappedNavProfileStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedNavProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
