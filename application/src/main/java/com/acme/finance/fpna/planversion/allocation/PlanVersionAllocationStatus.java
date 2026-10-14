package com.acme.finance.fpna.planversion.allocation;

/** Where a plan version allocation is in its life cycle. */
public enum PlanVersionAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PlanVersionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
