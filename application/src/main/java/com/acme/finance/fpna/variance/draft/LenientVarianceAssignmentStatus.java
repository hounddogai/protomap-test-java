package com.acme.finance.fpna.variance.draft;

/** Where a lenient variance assignment is in its life cycle. */
public enum LenientVarianceAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientVarianceAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
