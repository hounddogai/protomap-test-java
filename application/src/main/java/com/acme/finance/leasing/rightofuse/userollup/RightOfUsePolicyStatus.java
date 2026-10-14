package com.acme.finance.leasing.rightofuse.userollup;

/** Where a right of use policy is in its life cycle. */
public enum RightOfUsePolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RightOfUsePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
