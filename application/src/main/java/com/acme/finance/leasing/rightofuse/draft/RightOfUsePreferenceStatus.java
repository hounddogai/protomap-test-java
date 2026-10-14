package com.acme.finance.leasing.rightofuse.draft;

/** Where a right of use preference is in its life cycle. */
public enum RightOfUsePreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RightOfUsePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
