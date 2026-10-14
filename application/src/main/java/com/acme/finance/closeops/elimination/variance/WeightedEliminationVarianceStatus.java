package com.acme.finance.closeops.elimination.variance;

/** Where a weighted elimination variance is in its life cycle. */
public enum WeightedEliminationVarianceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedEliminationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
