package com.acme.finance.fpna.planversion.slot;

/** Where a lenient plan version adjustment is in its life cycle. */
public enum LenientPlanVersionAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientPlanVersionAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
