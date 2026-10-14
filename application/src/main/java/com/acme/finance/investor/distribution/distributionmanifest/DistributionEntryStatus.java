package com.acme.finance.investor.distribution.distributionmanifest;

/** Where a distribution entry is in its life cycle. */
public enum DistributionEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DistributionEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
