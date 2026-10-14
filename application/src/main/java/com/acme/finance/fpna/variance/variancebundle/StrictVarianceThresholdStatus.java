package com.acme.finance.fpna.variance.variancebundle;

/** Where a strict variance threshold is in its life cycle. */
public enum StrictVarianceThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictVarianceThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
