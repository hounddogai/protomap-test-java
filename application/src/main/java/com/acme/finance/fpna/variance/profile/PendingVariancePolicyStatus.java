package com.acme.finance.fpna.variance.profile;

/** Where a pending variance policy is in its life cycle. */
public enum PendingVariancePolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingVariancePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
