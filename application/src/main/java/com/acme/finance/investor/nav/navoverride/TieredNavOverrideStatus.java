package com.acme.finance.investor.nav.navoverride;

/** Where a tiered nav override is in its life cycle. */
public enum TieredNavOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredNavOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
