package com.acme.finance.fpna.variance.cycle;

/** Where a variance rollup is in its life cycle. */
public enum VarianceRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VarianceRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
