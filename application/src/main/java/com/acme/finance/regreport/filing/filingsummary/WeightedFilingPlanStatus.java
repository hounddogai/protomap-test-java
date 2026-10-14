package com.acme.finance.regreport.filing.filingsummary;

/** Where a weighted filing plan is in its life cycle. */
public enum WeightedFilingPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedFilingPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
