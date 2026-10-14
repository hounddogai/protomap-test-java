package com.acme.finance.investor.nav.navdigest;

/** Where a strict nav digest is in its life cycle. */
public enum StrictNavDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictNavDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
