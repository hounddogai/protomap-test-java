package com.acme.finance.investor.allocation.profile;

/** Where a allocation policy is in its life cycle. */
public enum AllocationPolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AllocationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
