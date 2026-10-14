package com.acme.finance.taxops.withholding.milestone;

/** Where a global withholding threshold is in its life cycle. */
public enum GlobalWithholdingThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalWithholdingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
