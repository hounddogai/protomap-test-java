package com.acme.finance.fpna.planversion.policy;

/** Where a tiered plan version override is in its life cycle. */
public enum TieredPlanVersionOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredPlanVersionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
