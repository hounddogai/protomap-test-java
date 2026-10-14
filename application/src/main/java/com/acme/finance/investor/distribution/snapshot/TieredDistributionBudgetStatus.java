package com.acme.finance.investor.distribution.snapshot;

/** Where a tiered distribution budget is in its life cycle. */
public enum TieredDistributionBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredDistributionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
