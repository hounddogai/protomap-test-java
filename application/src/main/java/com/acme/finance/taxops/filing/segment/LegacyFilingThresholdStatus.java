package com.acme.finance.taxops.filing.segment;

/** Where a legacy filing threshold is in its life cycle. */
public enum LegacyFilingThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyFilingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
