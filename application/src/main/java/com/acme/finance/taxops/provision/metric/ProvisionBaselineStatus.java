package com.acme.finance.taxops.provision.metric;

/** Where a provision baseline is in its life cycle. */
public enum ProvisionBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ProvisionBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
