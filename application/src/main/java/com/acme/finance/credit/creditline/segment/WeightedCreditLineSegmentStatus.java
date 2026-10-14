package com.acme.finance.credit.creditline.segment;

/** Where a weighted credit line segment is in its life cycle. */
public enum WeightedCreditLineSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedCreditLineSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
