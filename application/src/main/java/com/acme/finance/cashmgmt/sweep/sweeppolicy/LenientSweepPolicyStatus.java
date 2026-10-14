package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** Where a lenient sweep policy is in its life cycle. */
public enum LenientSweepPolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientSweepPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
