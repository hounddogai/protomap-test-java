package com.acme.finance.investor.distribution.target;

/** Where a seasonal distribution target is in its life cycle. */
public enum SeasonalDistributionTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalDistributionTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
