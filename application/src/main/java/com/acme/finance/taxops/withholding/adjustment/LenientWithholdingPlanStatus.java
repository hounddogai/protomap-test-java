package com.acme.finance.taxops.withholding.adjustment;

/** Where a lenient withholding plan is in its life cycle. */
public enum LenientWithholdingPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientWithholdingPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
