package com.acme.finance.investor.distribution.allocation;

/** Where a default distribution override is in its life cycle. */
public enum DefaultDistributionOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultDistributionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
