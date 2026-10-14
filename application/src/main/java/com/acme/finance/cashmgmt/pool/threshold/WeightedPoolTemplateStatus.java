package com.acme.finance.cashmgmt.pool.threshold;

/** Where a weighted pool template is in its life cycle. */
public enum WeightedPoolTemplateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedPoolTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
