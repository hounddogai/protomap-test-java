package com.acme.finance.taxops.provision.profile;

/** Where a global provision window is in its life cycle. */
public enum GlobalProvisionWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalProvisionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
