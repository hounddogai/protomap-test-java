package com.acme.finance.investor.distribution.mapping;

/** Where a distribution mapping is in its life cycle. */
public enum DistributionMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DistributionMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
